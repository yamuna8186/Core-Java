package com.languagefundamentals;

import java.util.Scanner;

public class NumbersLogic {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		NumbersLogic b = new NumbersLogic();

		System.out.println("Enter First Number:");
		int a = sc.nextInt();

		System.out.println("Enter Second Number:");
		int c = sc.nextInt();

		System.out.println("Enter Third Number:");
		int d = sc.nextInt();

		System.out.println("Enter Age:");
		int age = sc.nextInt();

		System.out.println("Enter Year:");
		int year = sc.nextInt();

		b.evenOdd(a);
		b.positiveNegative(a);
		b.largestTwo(a, c);
		b.largestThree(a, c, d);
		b.smallestThree(a, c, d);
		b.votingEligibility(age);
		b.leapYear(year);
	}

	void evenOdd(int n) {

		if (n % 2 == 0) {
			System.out.println("First number Even Number");
		}else {
			System.out.println("first number Odd Number");
		}
	}

	void positiveNegative(int n) {

		if (n > 0) {
			System.out.println("second number Positive Number");
		}else if (n < 0) {
			System.out.println("second number Negative Number");
		}else {
			System.out.println("second number Zero");
		}
	}

	void largestTwo(int a, int b) {

		if (a > b) {
			System.out.println("in first and second numbers Largest is : " + a);
		}else {
			System.out.println("in first and second numbers Largest is : " + b);
		}
	}

	void largestThree(int a, int b, int c) {

		if (a >= b && a >= c) {
			System.out.println("in first,second and third numbers Largest is : " + a);
		}else if (b >= a && b >= c) {
			System.out.println("in first,second and third numbers Largest is Largest is : " + b);
		}else {
			System.out.println("in first,second and third numbers Largest is Largest is : " + c);
		}
	}

	void smallestThree(int a, int b, int c) {

		if (a <= b && a <= c) {
			System.out.println("Smallest: " + a);
		}else if (b <= a && b <= c) {
			System.out.println("Smallest: " + b);
		}else {
			System.out.println("Smallest: " + c);
		}
	}

	void votingEligibility(int age) {

		if (age >= 18) {
			System.out.println("age is Eligible for Voting");
		}else {
			System.out.println("age is Not Eligible for Voting");
		}
	}

	void leapYear(int year) {

		if (year % 400 == 0 || year % 4 == 0 && year % 100 != 0) {
			System.out.println("born in Leap Year");
		}else {
			System.out.println("born in Not a Leap Year");
		}
	}
}