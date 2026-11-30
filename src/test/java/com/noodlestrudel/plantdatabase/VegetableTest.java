package com.noodlestrudel.plantdatabase;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VegetableTest {

    @Test
    void testConstructorAndGetters() {
        String name = "Carrot";
        String light = "Full Sun";
        String soil = "Loam";
        String water = "Moderate";
        String temp = "60-80F";
        String humidity = "50%";
        String season = "Summer";
        String flavor = "Sweet";
        String whenToFertilize = "Monthly";
        String hardinessZone = "5-9";

        Vegetable vegetable = new Vegetable(name, light, soil, water, temp, humidity, season, flavor, whenToFertilize, hardinessZone);

        assertEquals(name, vegetable.getName());
        assertEquals(light, vegetable.getLight());
        assertEquals(soil, vegetable.getSoil());
        assertEquals(water, vegetable.getWater());
        assertEquals(temp, vegetable.getTemp());
        assertEquals(humidity, vegetable.getHumidity());
        assertEquals(season, vegetable.getSeason());
        assertEquals(flavor, vegetable.getFlavor());
        assertEquals(whenToFertilize, vegetable.getWhenToFertilize());
        assertEquals(hardinessZone, vegetable.getHardinessZone());
    }

    @Test
    void testGrowthMethod() {
        String name = "Tomato";
        String light = "Partial Shade";
        String soil = "Clay";
        String water = "High";
        String temp = "50-80F";
        String humidity = "60%";
        String season = "Summer";
        String flavor = "Acidic";
        String whenToFertilize = "Bi-weekly";
        String hardinessZone = "4-8";

        Vegetable vegetable = new Vegetable(name, light, soil, water, temp, humidity, season, flavor, whenToFertilize, hardinessZone);

        String expectedGrowth = "The vegetable grows best in hardiness zone(s)" + hardinessZone +
                                " and is ready for harvest in " + season + ". It has a " +
                                flavor + " flavor. You should fertilize " + whenToFertilize + ".";

        assertEquals(expectedGrowth, vegetable.growth());
    }
}