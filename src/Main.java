import command.*;
import controller.ConsoleMenu;
import persistence.FileManager;
import service.DeviceManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);
    private static final String SAVE_FILE_PATH = "appliances.dat";

    public static void main(String[] args) {
        logger.info(">>> Програма запускається..."); // Лог старту

        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager(SAVE_FILE_PATH);
        DeviceManager deviceManager = new DeviceManager(scanner, fileManager);
        ConsoleMenu menu = new ConsoleMenu(deviceManager, scanner);

        System.out.println("Програма управління електроприладами запущена.");
        menu.run();

        logger.info(">>> Програма завершила роботу."); // Лог фінішу
    }
}