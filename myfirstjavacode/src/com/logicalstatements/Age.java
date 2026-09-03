package com.logicalstatements;

import java.util.Scanner;

public class Age {

	int age;

	public static void main(String[] args) {
		Age a = new Age();
		System.out.println("main method started !!");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		a.age = sc.nextInt();

		a.ageCalculation();

		System.out.println("main method ended !!");
		
		sc.close();

	}

	void ageCalculation() {
		if (age > 60) {
			System.out.println("you are lucky guy  !!");
		} else if (age >= 46 && age <= 60) {
			System.out.println("you are old rey !!");
		} else if (age >= 36 && age <= 45) {
			System.out.println("you are middle age rey !!");
		} else if (age >= 20 && age <= 35) {
			System.out.println("you are young rey !!");
		} else if (age >= 13 && age <= 19) {
			System.out.println("you are teen rey !!");
		} else if (age >= 12 && age <= 6) {
			System.out.println("you are child rey !!");
		} else if (age >= 5 && age <= 0) {
			System.out.println("you are kidd rey !!");
		}else {
			System.out.println("are you reaaly human");
		}
		
		
	}

}


