package com.javaconstructors;

public class BankAccountclsprac {

	long accountNumber;
	String customerName;
	double balance;
	String bankName = "SBI";

	BankAccountclsprac() {
		System.out.println("No arg constructor");

		accountNumber = 10001;
		customerName = "Yamuna";
		balance = 5000;
	}
	
	BankAccountclsprac(long accountNumber, String customerName, double balance) {
		System.out.println("Arg constructor");

		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.balance = balance;
	}
	
	BankAccountclsprac(long accountNumber, String customerName) {
		System.out.println("Arg constructor");

		this.accountNumber = accountNumber;
		this.customerName = customerName;
	}

	public static void main(String[] args) {

		BankAccountclsprac b1 = new BankAccountclsprac();

		b1.display();

		BankAccountclsprac b2 = new BankAccountclsprac();

		b2.accountNumber = 10002;
		b2.customerName = "Vijaya";
		b2.balance = 10000;

		b2.display();

		BankAccountclsprac b3 = new BankAccountclsprac(10003, "Navya", 15000);

		b3.display();
		
		BankAccountclsprac b4 = new BankAccountclsprac(12345, "harini");
		b4.display();
	}

	void display() {

		System.out.println("Account Number: " + accountNumber);
		System.out.println("Customer Name: " + customerName);
		System.out.println("Balance: " + balance);
		System.out.println("Bank Name: " + bankName);
		System.out.println("-------------------------");
	}
}