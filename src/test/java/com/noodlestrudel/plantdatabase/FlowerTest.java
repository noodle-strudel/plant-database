package com.noodlestrudel.plantdatabase;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlowerTest {

    private Flower flower;

    @BeforeEach
    void setUp() {
        // Set up a standard Flower instance for tests
        flower = new Flower("Rose", "Full Sun", "Loam", "Moderate", "Warm", "Medium", "Red", "Spring", 5);
    }

    @Test
    void testFlowerConstructorAndInheritedGetters() {
        // Test that Flower can be instantiated and inherits AbstractPlant getters correctly
        assertNotNull(flower, "Flower should be instantiable.");
        assertEquals("Rose", flower.getName());
        assertEquals("Full Sun", flower.getLightNeed());
        assertEquals("Loam", flower.getSoilNeed());
        assertEquals("Moderate", flower.getWaterNeed());
        assertEquals("Warm", flower.getTempNeed());
        assertEquals("Medium", flower.getHumidityNeed());
    }

    @Test
    void testFlowerSpecificGetters() {
        // Test Flower-specific data members (via indirect testing or by relying on toString/growth)
        // Since petalColor, season, and petalCount are private, we primarily test their effect in other methods.
        // We will verify the toString() and growth() methods which use these fields.
    }

    @Test
    void testFlowerToString() {
        // Expected format: AbstractPlant toString() + Flower specific info
        String expectedString = "Name: Rose\nLight: Full Sun\nSoil: Loam\nWater: Moderate\nTemperature: Warm\nHumidity: Medium\nPetal Color: Red\nPetal Count: 5\nBloom Season: Spring\n";
        assertEquals(expectedString, flower.toString());
    }

    @Test
    void testFlowerGrowthMethod() {
        // Test the overridden growth() method
        String expectedGrowth = "The flower has 5 Red petals, with a peak blooming season in Spring.";
        assertEquals(expectedGrowth, flower.growth());
    }
}
