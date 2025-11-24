package service;

import model.Appliance;
import model.Fridge;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.FileManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeviceManagerTest {
    private DeviceManager deviceManager;
    private Scanner mockScanner;
    private FileManager mockFileManager;
    private List<Appliance> testList;

    @BeforeEach
    void setUp() {
        mockScanner = mock(Scanner.class);
        mockFileManager = mock(FileManager.class);
        testList = new ArrayList<>();
        testList.add(new Fridge("Fridge1", 200, 4));

        when(mockFileManager.loadData()).thenReturn(testList);
        deviceManager = new DeviceManager(mockScanner, mockFileManager);
    }

    @Test
    void testFullCycle() {
        // Перевіряємо всі методи по черзі в одному тесті

        // 1. Показати
        deviceManager.showAllAppliances();

        // 2. Сортувати
        deviceManager.sortByPower();

        // 3. Рахувати потужність (спочатку 0)
        deviceManager.calculateTotalPower();

        // 4. Увімкнути
        when(mockScanner.nextLine()).thenReturn("1");
        deviceManager.toggleApplianceState();

        // 5. Рахувати потужність (тепер 200)
        deviceManager.calculateTotalPower();

        // 6. Зберегти
        deviceManager.saveData();
        verify(mockFileManager, atLeastOnce()).saveData(anyList());

        // 7. Знайти
        when(mockScanner.nextLine()).thenReturn("100", "300");
        deviceManager.findByPowerRange();
    }

    @Test
    void testAddAndRemove() {
        // Додавання
        when(mockScanner.nextLine()).thenReturn("1", "NewFridge", "500", "-10");
        deviceManager.addAppliance();

        // Видалення
        when(mockScanner.nextLine()).thenReturn("1");
        deviceManager.removeAppliance();
    }
}