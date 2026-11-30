package com.noodlestrudel.plantdatabase;

public class Main {
  static void main(String[] args) {
    Flower myFlower = new Flower(
        "Hydrangea",
        "Morning sun and afternoon shade",
        "Well-drained soil",
        "Consistent moisture",
        "Temperature",
        "50%",
        "Blue",
        "Spring",
        1000);
    Vegetable myVegetable = new Vegetable(
        "Corn",
        "Full sun",
        "Well drained, pH 5.8-7.0",
        "Even moisture, not soggy",
        "Warm",
        "Medium",
        "Summer",
        "Sweet",
        "before and during the growth spurt",
        "3-11"
    );

    Garden myGarden = new Garden("Backyard");
    myGarden.addPlant(myFlower);
    myGarden.addPlant(myVegetable);

    System.out.println(myGarden);

  }
}
