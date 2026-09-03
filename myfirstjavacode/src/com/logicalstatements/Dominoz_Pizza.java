//Create a Java program to calculate a customer's pizza bill based on pizza size, quantity, and delivery distance.
//
//Requirements:
//S → 70
//M → 100
//L→150
//
//Create the following methods:
//
//double getpizzaPrice(char size) → Return the pizza price based on the selected size.
//
//doublecalculatepizzacost(double price, int quantity) → Return the total pizza cost based on price and quantity. 
//
//doublecalculateDeliverycharge(double distance)
// > Return delivery charge: 0-10 km = 70rs, "11-20 km = 100, >20 km = 150.
//
//doublecalculateFinalBill(double pizzacost, double deliverycharge) → Return the final bill by adding pizza cost and delivery charge.
//
//Ask the user for:
//Pizza size ('S/M/L),
//Quantity,
//Delivery distance.
//
//output: -
//Display a bill summary containing pizza size, price, quantity, pizza cost, delivery charge, and final bill.
//
//Note: Invalid size, quantity "‹= 0", and negative distance.

package com.logicalstatements;

import java.util.Scanner;

public class Dominoz_Pizza {

//	static char size1;
//	static double price;
//	static int quantity;
//	static double distance;
//	

	public static void main(String[] args) {
		System.out.println("------welcome to Dominoz---------");

		Dominoz_Pizza dp = new Dominoz_Pizza();

		Scanner sc = new Scanner(System.in);

		System.out.println("Please select your pizza size:");
		char size = sc.next().charAt(0);
		getpizzaPrice(size);

		System.out.println("please enter quantity:");
		int quantity = sc.nextInt();

		System.out.println("please enter distance from your location:");
		double distance = sc.nextDouble();

		double price = getpizzaPrice(Character.toUpperCase(size));
		if (price == -1) {
			System.out.println("your pizza isze is invalid");
			return;
		} else {
		}

		if (quantity <= 0) {
			System.out.println("quantity must above 0 quantity");
			return;
		} else {

		}

		if (distance < 0 || distance > 50) {
			System.out.println("distance is invalid");
			return;
		} else {
			
		}

		double pizzaCost = calculatepizzacost(price, quantity);
		double deliveryCharge = calculateDeliverycharge(distance);
		double finalBill = calculateFinalBill(pizzaCost, deliveryCharge);

		System.out.println("--------------------------------");
		System.out.println("Pizza Size : " + size);
		System.out.println("Each Pizza Cost : " + price + " rs");
		System.out.println("Pizza Quantity : " + quantity);
		System.out.println("Pizza Cost : " + pizzaCost + " rs");
		System.out.println("Delivery Charges : " + deliveryCharge + " rs");
		System.out.println("--------------------------------");
		System.out.println("Final Bill : " + finalBill + " rs");
		System.out.println("--------------------------------");

		sc.close();

	}

	static double getpizzaPrice(char size) {

		switch (size) {
		case 'S':
			return 70;
		case 'M':
			return 100;
		case 'L':
			return 150;
		default:
			return -1;
		}

//		if(size == 's' || size == 'S') {
//			return 70;
//		}else if(size =='m'|| size =='M') {
//			return 100;
//		}else if(size == 'l' || size =='L') {
//			return 150;
//		}else {
//			System.out.println("pizza size is invalid");
//			return -1;
//		}
	}

	static double calculatepizzacost(double price, int quantity) {
		return price * quantity;
	}

	static double calculateDeliverycharge(double distance) {
		if (distance >= 0 && distance <= 10) {
			return 70;
		} else if (distance >= 11 && distance <= 20) {
			return 100;
		} else if (distance > 20 && distance <= 50) {
			return 150;
		} else {
			return 0;
		}
	}

	static double calculateFinalBill(double pizzacost, double deliverycharge) {
		return pizzacost + deliverycharge;
	}
}
