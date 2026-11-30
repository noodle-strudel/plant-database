package com.noodlestrudel.plantdatabase;

public class Vegetable extends AbstractPlant{
  private final String season;
  private final String flavor;
  private final String whenToFertilize;
  private final String hardinessZone;

  /**
   * Constructor for the Vegetable class.
   *
   * @param name     Name of the plant.
   * @param light    Light need for the plant.
   * @param soil     Soil type for the plant.
   * @param water    Watering requirement for the plant.
   * @param temp     Temperature requirement for the plant.
   * @param humidity Humidity requirement for the plant.
   */
  public Vegetable(
      String name, String light,
      String soil, String water,
      String temp, String humidity,
      String season, String flavor,
      String whenToFertilize, String hardinessZone) {
    super(name, light, soil, water, temp, humidity);
    this.season = season;
    this.flavor = flavor;
    this.whenToFertilize = whenToFertilize;
    this.hardinessZone = hardinessZone;
  }

  /**
   * Describes the growth details of the vegetable.
   *
   * @return A description of how the vegetable grows.
   */
  @Override
  public String growth() {
    return "The vegetable grows best in hardiness zone(s)" + this.hardinessZone +
        " and is ready for harvest in " + this.season + ". It has a " +
        this.flavor + " flavor. You should fertilize " + this.whenToFertilize + ".";
  }

  public String toString() {
    String formattedString = "Hardiness zone: %s\nFertilization: %s\nFlavor Profile: %s\nSeason: %s\n";
    return super.toString() + formattedString.formatted(
        this.hardinessZone, this.whenToFertilize, this.flavor, this.season
    );
  }

  public String getSeason() {
    return this.season;
  }

  public String getFlavor() {
    return flavor;
  }

  public String getWhenToFertilize() {
    return whenToFertilize;
  }

  public String getHardinessZone() {
    return hardinessZone;
  }
}
