package com.oops.overriding;

public class Car extends Vehicle {

    public Car(String model, String brand) {
        super(model, brand);
    }

    @Override
    void getMileage() {
        super.getMileage();
        System.out.println("Excellent mileage for this car!");
    }

    String[] showAccessories(String[] acc) {
        return acc;
    }
}
