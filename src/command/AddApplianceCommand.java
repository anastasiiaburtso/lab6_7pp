package command;

import service.DeviceManager;

public class AddApplianceCommand implements Command {
    private final DeviceManager deviceManager;

    public AddApplianceCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Додати прилад'");
        deviceManager.addAppliance();
    }

    @Override
    public String getDescription() {
        return "Додати новий прилад";
    }
}