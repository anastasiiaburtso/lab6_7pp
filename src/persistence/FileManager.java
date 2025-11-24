package persistence;

import model.Appliance;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Відповідає за збереження (серіалізацію) та завантаження (десеріалізацію)
 * списку приладів у файл.
 */

public class FileManager {
    // Створення логера
    private static final Logger logger = LogManager.getLogger(FileManager.class);
    private final String filePath;

    public FileManager(String filePath) {
        this.filePath = filePath;
    }

    /**
      * Завантажує список приладів з файлу.
      * @return Список приладів або порожній список, якщо файл не знайдено.
      */
    @SuppressWarnings("unchecked") // Прибирання попередження про 'cast'
    public List<Appliance> loadData() {
        // Авто-закриття потоків
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {

            // Читання об'єкта з файлу і "перетворення" його до типу List<Appliance>
            Object data = ois.readObject();

            logger.info("Дані успішно завантажено з файлу: {}", filePath);
            System.out.println("[FileManager] Дані успішно завантажено з " + filePath);
            return (List<Appliance>) data;

        } catch (FileNotFoundException e) {
            logger.warn("Файл збереження не знайдено. Буде створено новий.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            // КРИТИЧНА ПОМИЛКА (error) -> Це активує відправку пошти!
            logger.error("Критична помилка при завантаженні даних!", e);
            return new ArrayList<>(); // Повертання порожнього списоку у разі помилки
        }
    }

    // Поточний список приладів для збереження.
    public void saveData(List<Appliance> appliances) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            // Просто записується весь список як один об'єкт у файл
            oos.writeObject(appliances);
            logger.info("Дані успішно збережено у файл: {}", filePath);
            System.out.println("[FileManager] Дані успішно збережено в " + filePath);

        } catch (IOException e) {
            // КРИТИЧНА ПОМИЛКА
            logger.error("Критична помилка при збереженні даних!", e);
        }
    }
}