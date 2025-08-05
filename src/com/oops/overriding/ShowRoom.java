package com.oops.overriding;

public class ShowRoom {
    public static void main(String[] args) {
        Vehicle vehicle = new Car("Honda City", "Honda");
        vehicle.getMileage();
        System.out.println("Type is " + vehicle.type);

        Car car = (Car) vehicle;
        String[] accessories = car.showAccessories(new String[]{"Seat Belt", "Seat Cover", "Fully AC"});
        for (String item : accessories) {
            System.out.println(item);
        }

        System.out.println();

        vehicle = new Bike("Shine", "Honda");
        vehicle.getMileage();
        System.out.println("Type is " + vehicle.type);
        Bike bike = (Bike) vehicle;
        String[] bikeAccessories = bike.bikeAccessories(new String[]{"Bike Helmet", "Bike Mirror", "250000"});
        for (String item : bikeAccessories) {
            System.err.println(item);
        }
    }
}
