
//1. Create a Java program to fulfill the following requirements:
//› Create a Vehicle class with a field type and a one-argument constructor accepting type.
//› Create a Car class that extends Vehicle,
//brand and price, and a three-argument constructor accepting type, brand, and price.
// > Create an ElectricCar class that extends Car, with a field batteryCapacity and a four-argument constructor accepting type, brand, price, and batteryCapacity.
//>  In the ElectricCar class, create an object by passing all four values.
//› The values should be passed from Electriccar to Car, and from Car to Vehicle through constructor chaining.
//› Create a display() method inside
//Electriccar and print type, brand, price, and batterycapacity.

package com.javaconstructors;

public class Electriccar extends Car {

	double batteryCapacity;
	
//	Electriccar(){
//		
//	}

	Electriccar(String type, String brand, double price, double batteryCapacity) {
//		super.type = type;
//		super.brand = brand;
//		super.price = price;
		super(type, brand, price);
		this.batteryCapacity = batteryCapacity;
	}

	public static void main(String[] args) {
		Electriccar e = new Electriccar("abcd", "efg", 250000.0, 500);
		e.method();
	}

	void method() {
		System.out.println("type:" + type);
		System.out.println("brand:" + brand);
		System.out.println("price:" + price);
		System.out.println("battery capacity:" + batteryCapacity);
	}
}

class Vehicle {

	String type;
	
//	Vehicle(){
//		System.out.println("Vehicle");
//	}

	Vehicle(String type) {
		this.type = type;
	}
	
//	public static void main(String[] args) {
//		
//	}
//
}

class Car extends Vehicle {
	String brand;
	double price;
	
//	Car(){
//		System.out.println("Car");
//	}

	Car(String type, String brand, double price) {
		super(type);
//		super.type = type;
		this.brand = brand;
		this.price = price;
	}

//	public static void main(String[] args) {
//		
//	}
}
