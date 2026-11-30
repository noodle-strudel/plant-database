package com.noodlestrudel.plantdatabase;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GardenTest {

    @Test
    void testConstructor() {
        String gardenName = "My Backyard";
        Garden garden = new Garden(gardenName);

        assertEquals(gardenName, garden.getName());
        assertTrue(garden.getMyPlants().isEmpty());
    }

    @Test
    void testAddPlant() {
        Garden garden = new Garden("Test Garden");
        Vegetable vegetable = new Vegetable("Lettuce", "Full Sun", "Sandy", "Moderate", "60-80F", "50%", "Spring", "Mild", "Monthly", "4-8");

        garden.addPlant(vegetable);

        assertEquals(1, garden.getMyPlants().size());
    }

    @Test
    void testToString() {
        Garden garden = new Garden("Herb Garden");
        Vegetable vegetable = new Vegetable("Basil", "Partial Shade", "Loam", "Moderate", "60-80F", "50%", "Summer", "Peppery", "When leaves turn yellow", "5-9");

        garden.addPlant(vegetable);

        String actualString = garden.toString();

        // Check structure and content robustly, acknowledging AbstractPlant's contribution
        assertTrue(actualString.contains("Garden Name: Herb Garden"));
        assertTrue(actualString.contains("1 plant(s)"));
        assertTrue(actualString.contains("Hardiness zone: 5-9"));
        assertTrue(actualString.contains("Fertilization: When leaves turn yellow"));
        assertTrue(actualString.contains("Flavor Profile: Peppery"));
        assertTrue(actualString.contains("Season: Summer"));
    }

    @Test
    void testToStringWithMultiplePlants() {
        Garden garden = new Garden("Mixed Garden");
        Vegetable veg1 = new Vegetable("Carrot", "Full Sun", "Loam", "Moderate", "60-80F", "50%", "Summer", "Sweet", "Monthly", "5-9");
        Vegetable veg2 = new Vegetable("Mint", "Partial Shade", "Soil", "Low", "50-80F", "60%", "Spring", "Minty", "Monthly", "4-8");

        garden.addPlant(veg1);
        garden.addPlant(veg2);

        String actualString = garden.toString();

        // Check size
        assertTrue(actualString.contains("2 plant(s)"));

        // Check content for veg1
        assertTrue(actualString.contains("Hardiness zone: 5-9"));
        assertTrue(actualString.contains("Flavor Profile: Sweet"));
        assertTrue(actualString.contains("Season: Summer"));

        // Check content for veg2
        assertTrue(actualString.contains("Hardiness zone: 4-8"));
        assertTrue(actualString.contains("Flavor Profile: Minty"));
        assertTrue(actualString.contains("Season: Spring"));
    }

    @Test
    void testToStringWithThreePlants() {
        Garden garden = new Garden("Triple Garden");
        Vegetable veg1 = new Vegetable("Tomato", "Full Sun", "Loam", "Moderate", "60-80F", "50%", "Summer", "Sweet", "Monthly", "5-9");
        Vegetable veg2 = new Vegetable("Mint", "Partial Shade", "Soil", "Low", "50-80F", "60%", "Spring", "Minty", "Monthly", "4-8");
        Vegetable veg3 = new Vegetable("Basil", "Partial Shade", "Loam", "Moderate", "60-80F", "50%", "Summer", "Peppery", "Monthly", "5-9");

        garden.addPlant(veg1);
        garden.addPlant(veg2);
        garden.addPlant(veg3);

        String actualString = garden.toString();

        // Check size
        assertTrue(actualString.contains("3 plant(s)"));

        // Check content for veg1
        assertTrue(actualString.contains("Hardiness zone: 5-9"));
        assertTrue(actualString.contains("Flavor Profile: Sweet"));
        assertTrue(actualString.contains("Season: Summer"));

        // Check content for veg2
        assertTrue(actualString.contains("Hardiness zone: 4-8"));
        assertTrue(actualString.contains("Flavor Profile: Minty"));
        assertTrue(actualString.contains("Season: Spring"));

        // Check content for veg3
        assertTrue(actualString.contains("Hardiness zone: 5-9"));
        assertTrue(actualString.contains("Flavor Profile: Peppery"));
        assertTrue(actualString.contains("Season: Summer"));
    }
}