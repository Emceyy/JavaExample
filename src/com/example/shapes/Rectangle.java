package com.example.shapes;

public class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return this.width * this.height;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Dikdörtgen -> Genişlik: %.2f, Yükseklik: %.2f%n", this.width, this.height);
    }
}