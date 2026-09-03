package com.javaconstructors;

public class Cardetailsclsprac {

	String brand;
	String model;
	double price;
	String fuelType = "Petrol";

	Cardetailsclsprac() {
		System.out.println("No arg constructor");

		brand = "Tata";
		model = "Nexon";
		price = 800000;
	}

	Cardetailsclsprac(String brand, String model, double price) {
		System.out.println("Arg constructor");

		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	public static void main(String[] args) {

		Cardetailsclsprac c1 = new Cardetailsclsprac();

		c1.display();

		Cardetailsclsprac c2 = new Cardetailsclsprac();

		c2.brand = "Hyundai";
		c2.model = "Creta";
		c2.price = 1200000;

		c2.display();

		Cardetailsclsprac c3 = new Cardetailsclsprac("Toyota", "Fortuner", 3500000);

		c3.display();
	}

	void display() {

		System.out.println("Brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Price: " + price);
		System.out.println("Fuel Type: " + fuelType);
		System.out.println("-------------------------");
	}
}