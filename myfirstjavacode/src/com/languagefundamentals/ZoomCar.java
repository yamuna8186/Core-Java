package com.languagefundamentals;

import java.util.Scanner;

public class ZoomCar {
	
	
	public static void main(String[] args) {
		ZoomCar zc = new ZoomCar();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter customer Name:");
		String customerName = sc.next();
		
		System.out.println("enter how many days:");
		double days = sc.nextDouble();
		
		zc.customerdetails(customerName);
		zc.perday();
		zc.insurance();
		zc.totalamount(days);
		
	}
	
	double perday() {
		return 1500;
	}
	
	double insurance() {
		return 500;
	}
	
	double totalamount( double days) {
		double perday = perday()*days;
		double totalamount = (perday()*days+insurance());
		System.out.println("Days Amount is:"+perday);
		System.out.println("Total Amount is:"+totalamount);
		return totalamount;
	}
	
	void customerdetails(String cusname) {
		System.out.println("Customer Name is:"+cusname);
		
	}
	
}
