package com.noodlestrudel.plantdatabase;

import java.util.ArrayList;
import java.util.List;

public class Garden {
  private final String name;
  private final List<AbstractPlant> myPlants;

  public Garden(String name) {
    this.name = name;
    this.myPlants = new ArrayList<>();
  }

  public void addPlant(AbstractPlant newPlant) {
    myPlants.add(newPlant);
  }

  public String toString() {
    String plants = "";
    for (AbstractPlant plant: myPlants) {
      plants = plants.concat(plant.toString());
      plants = plants.concat("\n");
    }
    return "Garden Name: " + this.name + "\n" +
        "-------------------------------\n" +
        this.myPlants.size() + " plant(s)\n" +
        "-------------------------------\n" +
        plants;
  }

  public String getName() {
    return this.name;
  }

  public List<AbstractPlant> getMyPlants() {
    return this.myPlants;
  }
}
