package com.noodlestrudel.plantdatabase;

public class Flower extends AbstractPlant{
  private final String petalColor;
  private final String season;
  private final int petalCount;

  public Flower(
      String myName, String myLight, String mySoil,
      String myWater, String myTemp, String myHumidity,
      String petalColor, String season, int petalCount) {
    super(myName, myLight, mySoil, myWater, myTemp, myHumidity);
    this.petalColor = petalColor;
    this.season = season;
    this.petalCount = petalCount;
  }

  /**
   * Describes the growth details of the flower.
   *
   * @return A description of how the flower grows.
   */
  @Override
  public String growth() {
    return "The flower has " + this.petalCount + " " + this.petalColor +
        " petals, with a peak blooming season in " + this.season + ".";
  }

  public String toString() {
    String formattedString = "Petal Color: %s\nPetal Count: %s\nBloom Season: %s\n";
    return super.toString() + formattedString.formatted(this.petalColor, this.petalCount, this.season);
  }
}
