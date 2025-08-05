package com.oops.overriding;

public class Vehicle {
    String model;
    String brand;
    String type = "XUV Type";

    public Vehicle(String model, String brand) {
        this.model = model;
        this.brand = brand;
    }

    void getMileage() {
        System.out.println("You selected a super vehicle with better performance.");
    }
}
