package com.languagefundamentals;

import java.util.Scanner;

public class EmployeeJob {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		EmployeeJob e = new EmployeeJob();

		System.out.println("Enter Employee ID:");
		int id = sc.nextInt();

		System.out.println("Enter Employee Name:");
		String name = sc.next();

		System.out.println("Enter Department:");
		sc.nextLine();
		String department = sc.nextLine();

		System.out.println("Enter Designation:");
		String designation = sc.nextLine();

		System.out.println("Enter Salary:");
		double salary = sc.nextDouble();

		System.out.println("Enter Attendance Days:");
		int attendance = sc.nextInt();

		System.out.println("Enter Experience:");
		int experience = sc.nextInt();

		System.out.println("Enter Bonus Percentage:");
		double bonus = sc.nextDouble();

		System.out.println("Enter Hike Percentage:");
		double hike = sc.nextDouble();

		System.out.println("Enter Tax Percentage:");
		double tax = sc.nextDouble();

		employeeDetails(id, name, department, designation);
		e.salaryDetails(salary, bonus, hike, tax);
		attendanceDetails(attendance);
		e.experienceDetails(experience);
	}

	static void employeeDetails(int id, String name, String department, String designation) {

		System.out.println("Employee ID: " + id);
		System.out.println("Employee Name: " + name);
		System.out.println("Department: " + department);
		System.out.println("Designation: " + designation);
	}

	void salaryDetails(double salary, double bonus, double hike, double tax) {

		double bonusAmount = salary * bonus / 100;
		double hikeAmount = salary * hike / 100;
		double taxAmount = salary * tax / 100;

		double finalSalary = salary + bonusAmount + hikeAmount - taxAmount;

		System.out.println("Bonus: " + bonusAmount);
		System.out.println("Salary Hike: " + hikeAmount);
		System.out.println("Tax: " + taxAmount);
		System.out.println("Final Salary: " + finalSalary);
	}

	static void attendanceDetails(int attendance) {
		System.out.println("Attendance Days: " + attendance);
	}

	void experienceDetails(int experience) {

		System.out.println("Experience: " + experience + " years");

		if (experience >= 2) {
			System.out.println("Eligible for Promotion");
		} else {
			System.out.println("Not Eligible for Promotion");
		}
	}
}