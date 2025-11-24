package command;

import service.DeviceManager;

public class RemoveApplianceCommand implements Command {
    private final DeviceManager deviceManager;

    public RemoveApplianceCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Видалити прилад'");
        deviceManager.removeAppliance();
    }

    @Override
    public String getDescription() {
        return "Видалити прилад";
    }
}