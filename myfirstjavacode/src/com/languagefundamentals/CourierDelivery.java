package com.languagefundamentals;

import java.util.Scanner;

public class CourierDelivery {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		CourierDelivery c = new CourierDelivery();

		System.out.println("Enter Customer Name:");
		String name = sc.next();

		System.out.println("Enter Courier ID:");
		int id = sc.nextInt();

		System.out.println("Enter Source:");
		String source = sc.next();

		System.out.println("Enter Destination:");
		String destination = sc.next();

		System.out.println("Enter Parcel Weight:");
		double weight = sc.nextDouble();

		System.out.println("Enter Price Per KG:");
		double price = sc.nextDouble();

		courierDetails(name, id, source, destination);
		c.deliveryDetails(weight, price);
	}

	static void courierDetails(String name, int id, String source, String destination) {

		System.out.println("Customer Name: " + name);
		System.out.println("Courier ID: " + id);
		System.out.println("Source: " + source);
		System.out.println("Destination: " + destination);
	}

	void deliveryDetails(double weight, double price) {

		double amount = weight * price;

		System.out.println("Parcel Weight: " + weight);
		System.out.println("Price Per KG: " + price);
		System.out.println("Delivery Amount: " + amount);
		System.out.println("Courier Booked Successfully");
	}
}