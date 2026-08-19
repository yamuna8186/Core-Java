package com.languagefundamentals;

import java.util.Scanner;

public class BankFinance {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		BankFinance b = new BankFinance();

		System.out.println("Enter Customer Name:");
		String name = sc.next();

		System.out.println("Enter Account Number:");
		long account = sc.nextLong();

		System.out.println("Enter Current Balance:");
		double balance = sc.nextDouble();

		System.out.println("Enter Deposit Amount:");
		double deposit = sc.nextDouble();

		System.out.println("Enter Withdrawal Amount:");
		double withdrawal = sc.nextDouble();

		System.out.println("Enter Loan Amount:");
		double loan = sc.nextDouble();

		System.out.println("Enter Interest Rate:");
		double rate = sc.nextDouble();

		System.out.println("Enter Loan Duration in Years:");
		int years = sc.nextInt();

		accountDetails(name, account);
		b.balanceDetails(balance, deposit, withdrawal);
		b.loanDetails(loan, rate, years);
	}

	static void accountDetails(String name, long account) {

		System.out.println("Customer Name: " + name);
		System.out.println("Account Number: " + account);
	}

	void balanceDetails(double balance, double deposit, double withdrawal) {

		double finalBalance = balance + deposit - withdrawal;

		System.out.println("Opening Balance: " + balance);
		System.out.println("Deposit Amount: " + deposit);
		System.out.println("Withdrawal Amount: " + withdrawal);
		System.out.println("Final Balance: " + finalBalance);
	}

	void loanDetails(double loan, double rate, int years) {

		double interest = loan * rate * years / 100;
		double total = loan + interest;
		double emi = total / (years * 12);

		System.out.println("Loan Amount: " + loan);
		System.out.println("Interest: " + interest);
		System.out.println("Total Payable: " + total);
		System.out.println("Monthly EMI: " + emi);
	}
}