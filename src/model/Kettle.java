package model;

public class Kettle extends Appliance {

    // Додавання serialVersionUID для серіалізації
    private static final long serialVersionUID = 1L;

    private final double volume; // Об'єм в літрах

    public Kettle(String name, int power, double volume) {
        super(name, power);
        this.volume = volume;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("-> " + getName() + " (чайник) увімкнено. Почав кип'ятити " + volume + "л води.");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("-> " + getName() + " (чайник) вимкнено.");
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Об'єм: %.1f л", volume);
    }
}