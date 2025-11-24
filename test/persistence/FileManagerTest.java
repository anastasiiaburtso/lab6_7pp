package persistence;

import model.Appliance;
import model.Fridge;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileManagerTest {

    // Назва файлу суто для тестів
    private final String TEST_FILE = "test_data.dat";
    // Створення менеджера, який працюватиме з цим тестовим файлом
    private final FileManager fileManager = new FileManager(TEST_FILE);

    // Цей метод запускається автоматично після кожного тесту
    @AfterEach
    void tearDown() {
        // Видалення тестового файлу, щоб не смітити на диску
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    void testSaveAndLoad() {
        // 1. Створення списоку і додавання туди одиного приладу
        List<Appliance> listToSave = new ArrayList<>();
        listToSave.add(new Fridge("TestFridge", 100, 4));

        // 2. Зберігання цього списоку у файл
        fileManager.saveData(listToSave);

        // 3. Одразу ж завантажування даних назад з файлу
        List<Appliance> loadedList = fileManager.loadData();

        // 4. Перевірка, чи те, що завантажили, співпадає з тим, що зберегли
        assertNotNull(loadedList); // Список не має бути null
        assertEquals(1, loadedList.size()); // У списку має бути 1 елемент
        // Перевірка, що назва приладу збереглася правильно
        assertEquals("TestFridge", loadedList.get(0).getName());
    }

    @Test
    void testLoadFromNonExistentFile() {
        // Спроба завантажити дані з файлу, якого ще не існує
        List<Appliance> list = fileManager.loadData();

        // Програма не має впасти, вона має повернути порожній список
        assertNotNull(list); // Не null
        assertTrue(list.isEmpty()); // Порожній
    }
}