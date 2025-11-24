package model;

import java.io.Serializable; // Дозволяє "заморожувати" цей об'єкт

public abstract class Appliance implements Serializable {

    // Номер версії для  "заморозки" (серіалізації)
    private static final long serialVersionUID = 1L;

    protected String name;
    protected int power;
    protected boolean isOn;

    public Appliance(String name, int power) {
        this.name = name;
        this.power = power;
        this.isOn = false; // За замовчуванням вимкнений
    }

    public abstract void turnOn();
    public abstract void turnOff();

    public int getPower() {
        return power;
    }

    public String getName() {
        return name;
    }

    public boolean isOn() {
        return isOn;
    }


    @Override
    public String toString() {
        String state = isOn ? "Увімкнено" : "Вимкнено";
        return String.format("%-25s | Потужність: %-5d Вт | Стан: %s", name, power, state);
    }
}