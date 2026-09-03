package com.logicalstatements;

import java.util.Scanner;

public class Matrimony {

	public static void main(String[] args) {
		System.out.println("----------welcome to our Matrimony website----------");

		Scanner sc = new Scanner(System.in);

		System.out.println("enter your name:");
		String name = sc.nextLine();
		System.out.println("Thanks for choosing our website!!" + name);

		System.out.println("enter your asserts:");
		double asserts = sc.nextDouble();

		System.out.println("enter your salary:");
		double salary = sc.nextDouble();

		if (asserts >= 50000000.00 && salary >= 25) {
			System.out.println("that's cool let us to know more about you");

			System.out.println("enter your age:");
			int age = sc.nextInt();

			if (age >= 22 && age <= 31) {
				System.out.println("that's perfect!! let's continue our conversation");

				System.out.println("enter your weight:");
				double weight = sc.nextDouble();

				System.out.println("enter your height:");
				double height = sc.nextDouble();

				if ((weight <= 71 && weight >= 55) && (height >= 5.4 && height <= 6.1)) {
					System.out.println("that hears so good");

					System.out.println("do you have sibilings:");
					int siblings = sc.nextInt();

					if (siblings > 0) {
						System.out.println("sorry to say this we looked for single child family!!");
					} else {
						System.out.println("perfectly matched this profile!! we will upated you later");
					}
				} else {
					System.out.println("so say this you are not matched");
				}
			} else {
				System.out.println("the age is not matched");
			}
		} else {
			System.out.println("you can leave for the day the requirements are does not matched");
		}

		sc.close();
	}

}
