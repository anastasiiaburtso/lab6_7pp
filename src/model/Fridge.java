package model;

public class Fridge extends Appliance {
    private static final long serialVersionUID = 1L;    // Свій номер версії
    private final int temperature;

    public Fridge(String name, int power, int temperature) {
        super(name, power); // Виклик конструктора базового класу Appliance
        this.temperature = temperature;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("-> " + getName() + " увімкнено.");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("-> " + getName() + " вимкнено.");
    }

    // Власні методи (за потреби)
    public int getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Температура: %d°C", temperature);
    }
}