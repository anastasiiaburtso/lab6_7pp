package controller;

import org.junit.jupiter.api.Test;
import service.DeviceManager;
import java.util.Scanner;
import static org.mockito.Mockito.*;

class ConsoleMenuTest {

    @Test
    void testRunAndExit() {
        // Створення фейка
        DeviceManager mockManager = mock(DeviceManager.class); // Тут назва 'mockManager'
        Scanner mockScanner = mock(Scanner.class);


        when(mockScanner.nextLine()).thenReturn("0");


        ConsoleMenu menu = new ConsoleMenu(mockManager, mockScanner);

        menu.run();
    }

    @Test
    void testShowHelp() {
        DeviceManager mockManager = mock(DeviceManager.class);
        Scanner mockScanner = mock(Scanner.class);

        // Сценарій: Спочатку "10" (Help), потім "0" (Exit)
        when(mockScanner.nextLine()).thenReturn("10", "0");

        ConsoleMenu menu = new ConsoleMenu(mockManager, mockScanner);
        menu.run();
    }
}