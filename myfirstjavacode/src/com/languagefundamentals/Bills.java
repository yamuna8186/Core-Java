package com.languagefundamentals;

import java.util.Scanner;

public class Bills {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Bills b = new Bills();

		System.out.println("Enter Customer Name:");
		String name = sc.next();

		System.out.println("Enter Bill Number:");
		int billNo = sc.nextInt();

		System.out.println("Enter Price:");
		double price = sc.nextDouble();

		System.out.println("Enter Quantity:");
		int quantity = sc.nextInt();

		System.out.println("Enter Discount Percentage:");
		double discount = sc.nextDouble();

		System.out.println("Enter Tax Percentage:");
		double tax = sc.nextDouble();

		billDetails(name, billNo);
		b.calculateBill(price, quantity, discount, tax);
	}

	static void billDetails(String name, int billNo) {

		System.out.println("Customer Name: " + name);
		System.out.println("Bill Number: " + billNo);
	}

	void calculateBill(double price, int quantity, double discount, double tax) {

		double total = price * quantity;
		double discountAmount = total * discount / 100;
		double amountAfterDiscount = total - discountAmount;
		double taxAmount = amountAfterDiscount * tax / 100;
		double finalAmount = amountAfterDiscount + taxAmount;

		System.out.println("Total Amount: " + total);
		System.out.println("Discount: " + discountAmount);
		System.out.println("Tax: " + taxAmount);
		System.out.println("Final Bill Amount: " + finalAmount);
	}
}