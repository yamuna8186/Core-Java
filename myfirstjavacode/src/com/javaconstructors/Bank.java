//Create a class called BankAccount with the following instance variables: accountNumber, accountHolderName, balance, branch
//Requirements:
//› Create a parameterized constructor to initialize all account details.
//>  Create a copy constructor that accepts another BankAccount object and copies its values.
//› Create a method displayAccountdetails) to display the account information.
//In the main method:
//Create an original BankAccount object.
//Create a second object using the copy constructor.
//Change the branch and balance of the copied account.
//Display both objects •

package com.javaconstructors;

public class Bank {
	
	int accountNumber;
	String accountHolderName;
	double balance;
	String branch;
	
	Bank(int accountNumber, String accountHolderName,double balance, String branch){
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.branch = branch;
	}
	
	Bank(Bank b1,double balance, String branch){
		this.accountNumber = b1.accountNumber;
		this.accountHolderName = b1.accountHolderName;
		this.balance = balance;
		this.branch = branch;
	}
	
	void display() {
		System.out.println("Account Number:"+accountNumber);
		System.out.println("Account Holder Name:"+accountHolderName);
		System.out.println("Account balance:"+balance);
		System.out.println("Branch:"+branch);
		System.out.println("_____________________________________");

	}
	
	public static void main(String[] args) {
		Bank b = new Bank(12345,"yamuna",5467.8,"SBI");
		b.display();
		
		Bank b1 = new Bank(b,34567.8,"Indian");
		b1.display();
	}

}
