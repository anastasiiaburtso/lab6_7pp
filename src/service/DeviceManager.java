package service;

import model.Appliance;
import model.Fridge;
import model.Kettle;
import model.Lamp;
import persistence.FileManager;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
/**
 * Отримувач (Receiver). Містить всю бізнес-логіку для управління приладами.
 */
public class DeviceManager {
    // Створення логера Log4j
    private static final Logger logger = LogManager.getLogger(DeviceManager.class);
    private List<Appliance> appliances;     // список приладів.

    // Для вводу даних
    private final Scanner scanner;

    // Для збереження/завантаження
    private final FileManager fileManager;


    public DeviceManager(Scanner scanner, FileManager fileManager) {
        this.scanner = scanner;
        this.fileManager = fileManager;
        this.loadData();
    }


    public void loadData() {
        System.out.println("...[Логіка] Завантаження даних з файлу...");
        // Делегування роботи FileManager
        this.appliances = fileManager.loadData();
    }

    public void showAllAppliances() {
        System.out.println("    Список всіх приладів    ");
        if (appliances.isEmpty()) {
            System.out.println("Список порожній. Додайте прилади (пункт 3).");
            return;
        }

        // Друкування списоку з індексами для  видалення/ввімкнення
        for (int i = 0; i < appliances.size(); i++) {
            System.out.println((i + 1) + ". " + appliances.get(i));
        }
    }

    public void addAppliance() {
        System.out.println("--- Додавання нового приладу ---");
        System.out.println("Який прилад ви хочете додати?");
        System.out.println("1. Холодильник");
        System.out.println("2. Лампа");
        System.out.println("3. Чайник");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine();
        Appliance newAppliance = null;

        try {
            switch (choice) {
                case "1":
                    newAppliance = createApplianceFridge();
                    break;
                case "2":
                    newAppliance = createApplianceLamp();
                    break;
                case "3":
                    newAppliance = createApplianceKettle();
                    break;
                default:
                    System.out.println("Неправильний вибір.");
                    logger.warn("Користувач обрав неіснуючий пункт меню при створенні: " + choice);
                    return;
            }

            if (newAppliance != null) {
                appliances.add(newAppliance);
                System.out.println("-> Прилад '" + newAppliance.getName() + "' успішно додано.");

                // ЛОГУВАННЯ (info - просто інформація)
                logger.info("Користувач додав новий прилад: {}", newAppliance.getName());
            }
        } catch (Exception e) {
            System.err.println("! Помилка створення приладу: " + e.getMessage());
        }
    }

    public void removeAppliance() {
        System.out.println("    Видалення приладу    ");
        showAllAppliances();
        if (appliances.isEmpty()) return;

        int index = readInt("Введіть номер приладу для видалення (0 для скасування): ", 0, appliances.size());

        if (index == 0) {
            System.out.println("Скасовано.");
            return;
        }

        Appliance removed = appliances.remove(index - 1); // -1, бо індексація з 0
        System.out.println("-> Прилад '" + removed.getName() + "' видалено.");

        logger.info("Користувач видалив прилад: {}", removed.getName());
    }

    public void toggleApplianceState() {
        System.out.println("    Увімкнення/Вимкнення приладу (Включити в розетку) ");
        showAllAppliances();
        if (appliances.isEmpty()) return;

        int index = readInt("Введіть номер приладу для увімк./вимк. (0 для скасування): ", 0, appliances.size());

        if (index == 0) {
            System.out.println("Скасовано.");
            return;
        }

        Appliance app = appliances.get(index - 1);
        if (app.isOn()) {
            app.turnOff();
        } else {
            app.turnOn();
        }
    }

    public void calculateTotalPower() {
        logger.debug("Початок розрахунку сумарної потужності.");

        System.out.println("    Розрахунок сумарної потужності (увімкнених)  ");
        int totalPower = 0;

        // "Stream API" - спосіб обробки колекцій в Java.
        totalPower = appliances.stream()
                .filter(Appliance::isOn) // тільки ті, що isOn == true
                .mapToInt(Appliance::getPower) // їх потужність
                .sum(); // Сумування

        // INFO: Результат операції
        logger.info("Розрахована сумарна потужність: {} Вт", totalPower);
        System.out.println("Загальна споживана потужність: " + totalPower + " Вт.");
    }

    public void sortByPower() {
        // DEBUG: Технічна інформація
        logger.debug("Запущено алгоритм сортування приладів.");

        System.out.println("    Сортування приладів за потужністю  ");
        if (appliances.isEmpty()) {
            // WARN: Це не помилка, але варто звернути увагу
            logger.warn("Спроба сортування порожнього списку.");
            System.out.println("Список порожній, нічого сортувати.");
            return;
        }

        // Сортування списку appliances на місці
        appliances.sort(Comparator.comparingInt(Appliance::getPower));

        System.out.println("Список відсортовано. Ось результат:");
        showAllAppliances();
    }

    public void findByPowerRange() {
        System.out.println("--- Пошук приладів у діапазоні потужності ---");
        int minPower = readInt("Введіть МІНІМАЛЬНУ потужність (Вт): ", 0, Integer.MAX_VALUE);
        int maxPower = readInt("Введіть МАКСИМАЛЬНУ потужність (Вт): ", minPower, Integer.MAX_VALUE);

        System.out.println("Знайдені прилади в діапазоні [" + minPower + " - " + maxPower + " Вт]:");

        // Знову використовуємо Stream API
        List<Appliance> found = appliances.stream()
                .filter(app -> app.getPower() >= minPower && app.getPower() <= maxPower)
                .collect(Collectors.toList());

        if (found.isEmpty()) {
            System.out.println("Приладів не знайдено.");
        } else {
            found.forEach(System.out::println); // Друк кожного знайденого елемента
        }
    }

    public void saveData() {
        System.out.println("[Логіка] Збереження даних у файл...");
        // Делегування роботи FileManager
        fileManager.saveData(appliances);
    }



    public void exit() {
        System.out.println("Завершення роботи програми.");
        System.exit(0);
    }


    private Appliance createApplianceFridge() {
        String name = readString("Введіть назву холодильника: ");
        int power = readInt("Введіть потужність (Вт): ", 1, 10000);
        int temp = readInt("Введіть цільову температуру (°C): ", -20, 10);
        return new Fridge(name, power, temp);
    }

    private Appliance createApplianceLamp() {
        String name = readString("Введіть назву лампи: ");
        int power = readInt("Введіть потужність (Вт): ", 1, 1000);
        int brightness = readInt("Введіть яскравість (%): ", 1, 100);
        return new Lamp(name, power, brightness);
    }

    private Appliance createApplianceKettle() {
        String name = readString("Введіть назву чайника: ");
        int power = readInt("Введіть потужність (Вт): ", 1, 5000);
        double volume = readDouble("Введіть об'єм (л): ", 0.5, 5.0);
        return new Kettle(name, power, volume);
    }

    // Приватні методи для безпечного читання вводу
    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    // методи-помічники для безпечного вводу
    private int readInt(String prompt, int min, int max) {
        int value = -1;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine());
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Введене число має бути в діапазоні [" + min + " - " + max + "].");
                    logger.warn("Користувач ввів число поза діапазоном: {}", value);
                }
            } catch (NumberFormatException e) {
                System.out.println("Неправильний формат. Будь ласка, введіть ціле число.");
                logger.warn("Користувач ввів некоректні дані (не число) при очікуванні int.");
            }
        }
    }

    private double readDouble(String prompt, double min, double max) {
        double value = -1;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(scanner.nextLine().replace(',', '.')); // (Заміна коми на крапку)
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Введене число має бути в діапазоні [" + min + " - " + max + "].");
                }
            } catch (NumberFormatException e) {
                System.out.println("Неправильний формат. Будь ласка, введіть число.");
            }
        }
    }
}