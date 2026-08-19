package com.languagefundamentals;

import com.languagefundamentals.EmployeeDetails;

public class EmployeeDetails {

	    static String employeeName = "JAMES";
	    static double monthlySalary = 5000;
	    int monthlyGST;
	    int monthlyPF;
	    int netMonthlySalary;
	    int annualGST;
	    int annualPF;
	    int annualNetSalary;

	    // Formulas for calculations
	    // Example Values (Salary = ₹5000)
	    // Monthly GST = 5000 × 3 / 100 = 150
	    // Monthly PF = 5000 × 2 / 100 = 100
	    // Net Monthly Salary = 5000 - 150 - 100 = 4750
	    // Annual GST = 150 × 12 = 1800
	    // Annual PF = 100 × 12 = 1200
	    // Annual Net Salary = 4750 × 12 = 57000

	    void calculateMonthlyPF() {
	        monthlyPF = (int)monthlySalary * 2 / 100;
	        System.out.println("Monthly PF : " + monthlyPF);
	    }

	    void calculateMonthlyGST() {
	        monthlyGST = (int)monthlySalary * 3 / 100;
	        System.out.println("Monthly GST : " + monthlyGST);
	    }

	    void calculateNetMonthlysalary() {
	        netMonthlySalary = (int)(monthlySalary - monthlyPF - monthlyGST);
	        System.out.println("Net Monthly Salary : " + netMonthlySalary);
	    }

	    void calculateAnnualGST() {
	        annualGST = monthlyGST * 12;
	        System.out.println("Annual GST : " + annualGST);
	    }

	    void calculateAnnualPF() {
	        annualPF = monthlyPF * 12;
	        System.out.println("ANNUAL PF: " + annualPF);
	    }

	    void calculateAnnualnetsalary() {
	        annualNetSalary = netMonthlySalary * 12;
	        System.out.println("Annual net salary : " + annualNetSalary);
	    }

	    void displayEmployeeDetails() {
	        System.out.println("Employee Name: " + employeeName);
	        System.out.println("Employee Salary: " + monthlySalary);
	    }

	    public static void main(String[] args) {
	        System.out.println("----- EMPLOYEE DETAILS -----");

	        EmployeeDetails e = new EmployeeDetails();

	        e.displayEmployeeDetails();
	        e.calculateMonthlyGST();
	        e.calculateMonthlyPF();
	        e.calculateNetMonthlysalary();
	        e.calculateAnnualGST();
	        e.calculateAnnualPF();
	        e.calculateAnnualnetsalary();
	    }
	}