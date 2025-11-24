package command;

import service.DeviceManager;

public class SaveDataCommand implements Command {
    private final DeviceManager deviceManager;

    public SaveDataCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Зберегти дані'");
        deviceManager.saveData();
    }

    @Override
    public String getDescription() {
        return "Зберегти дані";
    }
}