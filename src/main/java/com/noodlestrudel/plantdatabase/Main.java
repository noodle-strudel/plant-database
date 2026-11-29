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
    System.out.println(myFlower);
  }
}
