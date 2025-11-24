package controller;

import command.*;
import service.DeviceManager;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleMenu {
    private final Map<String, Command> commands = new LinkedHashMap<>();

    private final Scanner scanner;
    private final DeviceManager deviceManager;

    public ConsoleMenu(DeviceManager deviceManager, Scanner scanner) {
        this.deviceManager = deviceManager;
        this.scanner = scanner;
        init();
    }

    //  Метод реєстрації приймає і опис
    public void registerCommand(String key, Command command) {
        commands.put(key, command);
    }

    // передає описи в registerCommand
    public void init() {
        registerCommand("1",  new LoadDataCommand(deviceManager));
        registerCommand("2",  new ShowAllAppliancesCommand(deviceManager));
        registerCommand("3",  new AddApplianceCommand(deviceManager));
        registerCommand("4",  new RemoveApplianceCommand(deviceManager));
        registerCommand("5",  new ToggleApplianceStateCommand(deviceManager));
        registerCommand("6",  new CalculateTotalPowerCommand(deviceManager));
        registerCommand("7",  new SortByPowerCommand(deviceManager));
        registerCommand("8",  new FindByPowerRangeCommand(deviceManager));
        registerCommand("9",  new SaveDataCommand(deviceManager));
    }


    private void showMenu() {
        System.out.println("\n      МЕНЮ УПРАВЛІННЯ ЕЛЕКТРОПРИЛАДАМИ    ");
        // Динамічне будування меню з командами
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            // опис з самої команди
            System.out.println(entry.getKey() + ". " + entry.getValue().getDescription());
        }

        // Додавання пунктів, які не є командами
        System.out.println("-1. Довідка (Help)");
        System.out.println("0. Вихід (Exit)");
        System.out.print("Ваш вибір: ");

    }

    public void run() {
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim(); // .trim() прибирає зайві пробіли

            // Обробка спеціальних команд
            if (choice.equals("0")) {
                deviceManager.exit();
                break;
            }

            if (choice.equals("-1")) {
                runHelp(); // Викликання методу довідки
                continue; //  знову показати меню
            }

            // Обробка команд з мапи
            Command command = commands.get(choice);
            if (command != null) {
                command.execute(); // Виконуємо команду
            } else {
                System.out.println("Неправильний вибір. Будь ласка, спробуйте ще раз.");
            }
        }
    }


    /**
     * Динамічно генерує і показує довідку на основі
     * описів, що зберігаються в командах.
     */
    private void runHelp() {
        System.out.println("\n       Довідка по командах     ");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.println("  [" + entry.getKey() + "] - " + entry.getValue().getDescription());
        }
        System.out.println("  [-1] - Показати цю довідку");
        System.out.println("  [0]  - Завершити роботу програми");
    }
}