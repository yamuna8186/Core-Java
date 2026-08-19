package com.javaintro;

public class LabTask1 {

	static int a = 20;
	static int b = 5;

	static LabTask1 l1 = new LabTask1();

	static void addition() {
		LabTask1.subtraction();
		System.out.println("sum is:" + (a + b));
	}

	static void subtraction() {
		l1.multiplication();
		System.out.println("subtraction is:" + (a - b));
	}

	void multiplication() {
		l1.division();
		System.out.println("multiplication is:" + (a * b));
	}

	void division() {
		System.out.println("division is:" + (a % b));
	}

	public static void main(String[] args) {
		System.out.println("main method started..!");
		LabTask1.addition();
		System.out.println("main method ended..!");
	}

}
