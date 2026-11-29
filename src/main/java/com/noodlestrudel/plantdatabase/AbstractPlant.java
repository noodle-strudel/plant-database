package com.noodlestrudel.plantdatabase;

import java.io.Serializable;

/**
 * Abstract base class for plants.
 */
public abstract class AbstractPlant implements Serializable {
  private final String name;
  private final String lightNeed;
  private final String soilNeed;
  private final String waterNeed;
  private final String tempNeed;
  private final String humidityNeed;

  /**
   * Constructor for the AbstractPlant class.
   * @param name Name of the plant.
   * @param light Light need for the plant.
   * @param soil Soil type for the plant.
   * @param water Watering requirement for the plant.
   * @param temp Temperature requirement for the plant.
   * @param humidity Humidity requirement for the plant.
   */
  protected AbstractPlant(String name, String light, String soil, String water, String temp, String humidity) {
    this.name = name;
    this.lightNeed = light;
    this.soilNeed = soil;
    this.waterNeed = water;
    this.tempNeed = temp;
    this.humidityNeed = humidity;
  }

  /**
   * Describes the growth details of the plant.
   * @return A description of how the plant grows.
   */
  public abstract String growth();

  /**
   * Describes the plant object.
   * @return A description of the plant object.
   */
  public String toString() {
    String toStringFormat = "Name: %s\nLight: %s\nSoil: %s\nWater: %s\nTemperature: %s\nHumidity: %s\n";
    return toStringFormat.formatted(
        this.name, this.lightNeed,
        this.soilNeed, this.waterNeed,
        this.tempNeed, this.humidityNeed
    );
  }

  public String getName() {
    return name;
  }

  public String getLightNeed() {
    return lightNeed;
  }

  public String getSoilNeed() {
    return soilNeed;
  }

  public String getWaterNeed() {
    return waterNeed;
  }

  public String getTempNeed() {
    return tempNeed;
  }

  public String getHumidityNeed() {
    return humidityNeed;
  }
}
