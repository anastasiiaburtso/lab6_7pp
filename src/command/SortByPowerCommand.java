package command;

import service.DeviceManager;

public class SortByPowerCommand implements Command {
    private final DeviceManager deviceManager;

    public SortByPowerCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Сортувати за потужністю'");
        deviceManager.sortByPower();
    }

    @Override
    public String getDescription() {
        return "Сортувати за потужністю";
    }
}