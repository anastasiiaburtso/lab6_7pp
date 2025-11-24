package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplianceTest {

    @Test
    void testFridge() {
        Fridge fridge = new Fridge("FridgeTest", 200, -5);

        // Перевірка батьківських методів
        assertEquals("FridgeTest", fridge.getName());
        assertEquals(200, fridge.getPower());

        // Перевірка своїх методів
        assertEquals(-5, fridge.getTemperature());

        // Перевірка стану
        assertFalse(fridge.isOn());
        fridge.turnOn();
        assertTrue(fridge.isOn());
        fridge.turnOff();
        assertFalse(fridge.isOn());

        // Перевіррка toString
        assertNotNull(fridge.toString());
    }

    @Test
    void testLamp() {
        Lamp lamp = new Lamp("LampTest", 60, 100);

        assertEquals("LampTest", lamp.getName());
        assertEquals(60, lamp.getPower());
        assertEquals(100, lamp.getBrightness());

        lamp.turnOn();
        assertTrue(lamp.isOn());
        lamp.turnOff();
        assertFalse(lamp.isOn());

        assertNotNull(lamp.toString());
    }

    @Test
    void testKettle() {
        Kettle kettle = new Kettle("KettleTest", 1500, 1.7);

        assertEquals("KettleTest", kettle.getName());
        assertEquals(1500, kettle.getPower());
        assertEquals(1.7, kettle.getVolume(), 0.01);

        kettle.turnOn();
        assertTrue(kettle.isOn());
        kettle.turnOff();
        assertFalse(kettle.isOn());

        assertNotNull(kettle.toString());
    }
}