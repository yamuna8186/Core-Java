package com.languagefundamentals;

import java.util.Scanner;

public class BookingTickets {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		BookingTickets b = new BookingTickets();

		System.out.println("Enter Passenger Name:");
		String name = sc.next();

		System.out.println("Enter Booking Type:");
		String type = sc.next();

		System.out.println("Enter Source:");
		String source = sc.next();

		System.out.println("Enter Destination:");
		String destination = sc.next();

		System.out.println("Enter Number of Tickets:");
		int tickets = sc.nextInt();

		System.out.println("Enter Price Per Ticket:");
		double price = sc.nextDouble();

		System.out.println("Enter Available Seats:");
		int available = sc.nextInt();

		passengerDetails(name, source, destination);
		b.bookingDetails(type, tickets, price, available);
	}

	static void passengerDetails(String name, String source, String destination) {

		System.out.println("Passenger Name: " + name);
		System.out.println("Source: " + source);
		System.out.println("Destination: " + destination);
	}

	void bookingDetails(String type, int tickets, double price, int available) {

		if (tickets <= available) {

			double amount = tickets * price;

			System.out.println("Booking Type: " + type);
			System.out.println("Number of Tickets: " + tickets);
			System.out.println("Total Amount: " + amount);
			System.out.println("Booking Successful");

		} else {

			System.out.println("Seats Not Available");
		}
	}
}