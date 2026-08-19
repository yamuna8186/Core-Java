package com.javaintro;

public class LabTask2 {

	static int a = 20;
	static int b = 5;

	static {
		LabTask2 l2 = new LabTask2();
		l2.addition();
	}

	void addition() {
		subtraction();
		System.out.println("sum is:" + (a + b));
	}

	void subtraction() {
		multiplication();
		System.out.println("subtraction is:" + (a - b));
	}

	void multiplication() {
		division();
		System.out.println("multiplication is:" + (a * b));
	}

	void division() {
		System.out.println("division is:" + (a % b));
	}

	public static void main(String[] args) {

	}

}
