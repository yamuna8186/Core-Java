package com.javaintro;

public class ATM {
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method");
	}
	
	static String bn = "SBI";

	int an;
	int bal;

	void deposit() {
		bal = bal +2500;
		System.out.println();
		System.out.println("---------After Deposite-----------");
		System.out.println();
		System.out.println("Deposite :" + bal);
		System.out.println("-------------------------------");
		System.out.println();
	}

	void withdraw() {
		bal = bal-1000;
		System.out.println();
		System.out.println("---------After withdraw----------");
		System.out.println();
		System.out.println("Withdraw:" +bal);
		System.out.println("-------------------------------");
		System.out.println();
		
	}

	void checkBalance() {
		System.out.println();
		System.out.println("--------Main Balance-----------");
		System.out.println();
		System.out.println("checkBalance" + bal);
		System.out.println("--------------------------------");
		System.out.println();
	}

	public static void main(String[] args) {
		System.out.println("------Bank Customer1 Info---------");
		System.out.println();
		System.out.println("Bank Name:" + bn);
		ATM d = new ATM();
		d.an = 987654321;
		d.bal = 12345;
		System.out.println("Bank Number:" + d.an);
		System.out.println("Bank Balance:" + d.bal);
		System.out.println("----------------------------------");
		System.out.println();
		d.deposit();
		d.withdraw();
		d.checkBalance();
		
		
		System.out.println();
		System.out.println("------Bank Customer2 Info---------");
		System.out.println();
		ATM d2 = new ATM();
		d2.an = 123456789;
		d2.bal = 50000; 
		System.out.println("Bank Number: " + d2.an);
		System.out.println("Initial Balance: " + d2.bal);
		System.out.println("----------------------------------");
		
		
		d2.deposit();
		d2.withdraw();
		d2.checkBalance();
		
		d = null;
		System.gc();
		
		
		
	}

}
