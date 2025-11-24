package command;

import service.DeviceManager;

public class CalculateTotalPowerCommand implements Command {
    private final DeviceManager deviceManager;

    public CalculateTotalPowerCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Розрахувати сумарну потужність'");
        deviceManager.calculateTotalPower();
    }

    @Override
    public String getDescription() {
        return "Розрахувати сумарну потужність";
    }
}