package com.javaintro;

public class Bank {

	String ahn;
	int bal;
	String ifsc;
	static String bn;
	static int ac = 12010010;

	{
		ac = ac + 1; // or n++

	}
	void display() {
		System.out.println("Account Holder Name is:");
		System.out.println("Balance:" );
		System.out.println("Account Number is:" );
		System.out.println("IFSC:" );
		System.out.println("Branch Name:" );
	}

	public static void main(String[] args) {
		System.out.println("...........Bank Holders info.......");

		bn = "SBI";

		Bank b1 = new Bank();

		b1.ahn = "yamuna";
		b1.bal = 20000;
		b1.ifsc = "1yad";

		System.out.println("Account Holder Name is:" + b1.ahn);
		System.out.println("Balance:" + b1.bal);
		System.out.println("Account Number is:" + ac);
		System.out.println("IFSC:" + b1.ifsc);
		System.out.println("Branch Name:" + bn);

		Bank b2 = new Bank();

		b2.ahn = "lucky";
		b2.bal = 25000;
		b2.ifsc = "1gad";

		System.out.println("Account Holder Name is:" + b2.ahn);
		System.out.println("Balance:" + b2.bal);
		System.out.println("Account Number is:" + ac);
		System.out.println("IFSC:" + b2.ifsc);
		System.out.println("Branch Name:" + bn);

		Bank b3 = new Bank();

		b3.ahn = "yamuna";
		b3.bal = 20500;
		b3.ifsc = "1ymd";

		System.out.println("Account Holder Name is:" + b3.ahn);
		System.out.println("Balance:" + b3.bal);
		System.out.println("Account Number is:" + ac);
		System.out.println("IFSC:" + b3.ifsc);
		System.out.println("Branch Name:" + bn);
		
		System.out.println(".................................");

	}

}
