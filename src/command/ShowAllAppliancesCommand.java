package command;

import service.DeviceManager;

public class ShowAllAppliancesCommand implements Command {
    private final DeviceManager deviceManager;

    public ShowAllAppliancesCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Показати список приладів'");
        deviceManager.showAllAppliances();
    }

    @Override
    public String getDescription() {
        return "Показати список приладів";
    }
}