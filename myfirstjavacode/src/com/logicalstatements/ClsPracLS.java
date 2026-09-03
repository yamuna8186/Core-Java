package com.logicalstatements;

import java.util.Scanner;

public class ClsPracLS {

	public static void main(String[] args) {
		System.out.println("main method started");

		Scanner sc = new Scanner(System.in);
		System.out.println("enter your regularity related the classes:");
		boolean areYouComingToTheClassesRegularly = sc.nextBoolean();

		if (areYouComingToTheClassesRegularly) {
			System.out.println("good !! the basic criteria is matching to get a job");

			System.out.println("enter your regularity related the Mocks:");
			boolean areYouattendingMocks = sc.nextBoolean();

			if (areYouattendingMocks) {
				System.out.println("if yoou attend 30+ mocks you will get a job in your first 3 interviews");

				System.out.println("enter your regularity related weely tests: ");
				boolean areYouattendingTests = sc.nextBoolean();

				if (areYouattendingTests) {
					System.out.println("very good ");
				} else {
					System.out.println("you want a job without basic knowledge on present compition");
				}
			} else {
				System.out.println("why did you come and learn this course");
			}
		} else {
			System.out.println("you are diretly cheating your parents !!");
		}
	}

}
