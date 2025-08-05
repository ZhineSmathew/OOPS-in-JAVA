package com.oops.overriding;

public class Bike extends Vehicle {

	String type = "Cupe Type";
    public Bike(String model, String brand) {
        super(model, brand);
    }

    @Override
    void getMileage() {
        super.getMileage();
        System.out.println("Excellent mileage for this bike!");
    }

    String[] bikeAccessories(String[] acc) {
        return acc;
    }
}
