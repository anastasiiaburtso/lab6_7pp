package command;

import service.DeviceManager;

public class ToggleApplianceStateCommand implements Command {
    private final DeviceManager deviceManager;

    public ToggleApplianceStateCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Увімкнути/Вимкнути прилад'");
        deviceManager.toggleApplianceState();
    }

    @Override
    public String getDescription() {
        return "Увімкнути або Вимкнути прилад";
    }
}
