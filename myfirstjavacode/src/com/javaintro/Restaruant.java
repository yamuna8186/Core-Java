package com.javaintro;

public class Restaruant {
	
	int tableNumber;
	int seats;
	boolean status;
	String reserved;
	
	static String restaruantName;
	
	void reserveTable() {
		System.out.println("reserved table Number:" +tableNumber);
		
	}
	void cancelReservation() {
		System.out.println("Cancel reservation number:" +tableNumber);
	}
	void displayTableDetails() {
		changerestaruantName();
		System.out.println("Restaruant Name:"+restaruantName);
		System.out.println("Table Number" + tableNumber);
		System.out.println("seats :"+seats);
		System.out.println("Reserved:"+reserved);
		
	}
	void changerestaruantName() {
		restaruantName = "7 Star";
	}


	public static void main(String[] args) {
		System.out.println("*********Restaruant Details*********");
		
		restaruantName = "5 Star";
		Restaruant r = new Restaruant();
		r. tableNumber = 101;
		r.seats = 4;
		r.status = true;
		r.reserved = "yes";
		r.displayTableDetails();
		r.reserveTable();
		System.out.println();
		System.out.println();
		
		Restaruant r1 = new Restaruant();
		r1. tableNumber = 102;
		r1.seats = 6;
		r1.reserved = "yes";
		r1.displayTableDetails();
		r1.reserveTable();
		r1.cancelReservation();
		r1.status = false;
		
	}

}
