package com.example.shapes;

public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * this.radius * this.radius;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Daire -> Yarıçap: %.2f%n", this.radius);
    }
}