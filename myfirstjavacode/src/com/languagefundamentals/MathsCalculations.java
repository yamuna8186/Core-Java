package com.languagefundamentals;

import java.util.Scanner;

public class MathsCalculations {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		MathsCalculations m = new MathsCalculations();

		System.out.println("Enter First Number:");
		double a = sc.nextDouble();

		System.out.println("Enter Second Number:");
		double b = sc.nextDouble();

		System.out.println("Enter Principal Amount:");
		double principal = sc.nextDouble();

		System.out.println("Enter Rate:");
		double rate = sc.nextDouble();

		System.out.println("Enter Time:");
		double time = sc.nextDouble();

		calculator(a, b);
		m.simpleInterest(principal, rate, time);
		m.compoundInterest(principal, rate, time);
		m.rectangle(a, b);
		m.circle(a);
		m.percentage(a, b);
	}

	static void calculator(double a, double b) {

		System.out.println("Addition: " + (a + b));
		System.out.println("Subtraction: " + (a - b));
		System.out.println("Multiplication: " + (a * b));

		if (b != 0)
			System.out.println("Division: " + (a / b));
		else
			System.out.println("Cannot divide by zero");
	}

	void simpleInterest(double p, double r, double t) {

		double si = (p * r * t) / 100;

		System.out.println("Simple Interest: " + si);
	}

	void compoundInterest(double p, double r, double t) {

		double amount = p * Math.pow((1 + r / 100), t);
		double ci = amount - p;

		System.out.println("Compound Interest: " + ci);
	}

	void rectangle(double length, double width) {

		double area = length * width;
		double perimeter = 2 * (length + width);

		System.out.println("Rectangle Area: " + area);
		System.out.println("Rectangle Perimeter: " + perimeter);
	}

	void circle(double radius) {

		double area = Math.PI * radius * radius;
		double perimeter = 2 * Math.PI * radius;

		System.out.println("Circle Area: " + area);
		System.out.println("Circle Perimeter: " + perimeter);
	}

	void percentage(double obtained, double total) {

		double percentage = (obtained / total) * 100;

		System.out.println("Percentage: " + percentage);
	}
}