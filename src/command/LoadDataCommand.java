package command;

import service.DeviceManager;

public class LoadDataCommand implements Command {
    private final DeviceManager deviceManager;

    public LoadDataCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Завантажити дані'");
        deviceManager.loadData();
    }

    @Override
    public String getDescription() {
        return "Завантажити список приладів з файлу";
    }
}