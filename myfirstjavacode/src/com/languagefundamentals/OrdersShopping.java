package com.languagefundamentals;

import java.util.Scanner;

public class OrdersShopping {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		OrdersShopping o = new OrdersShopping();

		System.out.println("Enter Customer Name:");
		String customer = sc.next();

		System.out.println("Enter Product Name:");
		String product = sc.next();

		System.out.println("Enter Product Price:");
		double price = sc.nextDouble();

		System.out.println("Enter Quantity:");
		int quantity = sc.nextInt();

		System.out.println("Enter Discount Percentage:");
		double discount = sc.nextDouble();

		System.out.println("Enter Delivery Charge:");
		double delivery = sc.nextDouble();

		orderDetails(customer, product);
		o.calculateOrder(price, quantity, discount, delivery);
	}

	static void orderDetails(String customer, String product) {

		System.out.println("Customer Name: " + customer);
		System.out.println("Product Name: " + product);
		System.out.println("Order Placed Successfully");
	}

	void calculateOrder(double price, int quantity, double discount, double delivery) {

		double total = price * quantity;
		double discountAmount = total * discount / 100;
		double finalAmount = total - discountAmount + delivery;

		System.out.println("Product Total: " + total);
		System.out.println("Discount: " + discountAmount);
		System.out.println("Delivery Charge: " + delivery);
		System.out.println("Final Order Amount: " + finalAmount);
	}
}