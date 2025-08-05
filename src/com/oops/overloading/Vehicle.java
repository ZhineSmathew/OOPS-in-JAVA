package com.oops.overloading;

public class Vehicle {
	String brand;
	double price;
	String model;

	public Vehicle(String model) {
		super();
		this.model = model;
	}

	public Vehicle(double price, String model) {
		super();
		this.price = price;
		this.model = model; 
	}

	public Vehicle(String brand, double price, String model) {
		super();
		this.brand = brand;
		this.price = price;
		this.model = model;
	}

}
