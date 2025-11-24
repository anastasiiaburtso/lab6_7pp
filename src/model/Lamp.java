package model;

public class Lamp extends Appliance {

    // Додавання serialVersionUID для серіалізації
    private static final long serialVersionUID = 1L;

    private final int brightness; // Яскравість у %

    public Lamp(String name, int power, int brightness) {
        super(name, power);
        this.brightness = (brightness > 0 && brightness <= 100) ? brightness : 100;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("-> " + getName() + " (лампа) увімкнена. Яскравість: " + brightness + "%");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("-> " + getName() + " (лампа) вимкнена.");
    }

    public int getBrightness() {
        return brightness;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Яскравість: %d%%", brightness);
    }
}