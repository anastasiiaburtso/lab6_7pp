package command;

import service.DeviceManager;

public class FindByPowerRangeCommand implements Command {
    private final DeviceManager deviceManager;

    public FindByPowerRangeCommand(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
    }

    @Override
    public void execute() {
        System.out.println("-> Виконання команди 'Знайти за діапазоном потужності'");
        deviceManager.findByPowerRange();
    }

    @Override
    public String getDescription() {
        return "Знайти потужності за діапазоном";
    }
}