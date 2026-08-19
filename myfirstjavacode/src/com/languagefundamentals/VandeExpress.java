package com.languagefundamentals;

public class VandeExpress {

	String passengerName;
	int age;
	String source;
	String destination;
	int numberofTickets;
	int ticketAmount;
	
	static int totalTicketsBought;
	static int totalamount;
	static int price = 500;
	
	static  {
		System.out.println("Welcome to Vande Express thank you for choosing us");
	}
	
	void bookTicket() {
		 ticketAmount = (numberofTickets * price);
		 totalTicketsBought = totalTicketsBought + numberofTickets;
		 totalamount = totalamount + ticketAmount;
	}
	
	void displayBookingDetails() {
		System.out.println("Passenger Name: " + passengerName);
        System.out.println("Passenger age: " + age);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Total Number Of Tickets: " + numberofTickets);
        System.out.println("Total Amount: " + ticketAmount);
        System.out.println("Your Booking Is Successful !!!");
	}
	
	static void ticketCounter() {
		 System.out.println("\n===== Today Booking Details =====");
	        System.out.println("Total Tickets Booked : " + totalTicketsBought);
	        System.out.println("Total Amount Collected : Rs." + totalamount);
	}

    public static void main(String[] args) {
    	
    	
    	VandeExpress v1 = new VandeExpress();

        v1.passengerName = "yamuna";
        v1.age = 21;
        v1.source = "HYD";
        v1.destination = "VIJ";
        v1.numberofTickets = 4;
        
        System.out.println();
        v1.bookTicket();
        v1.displayBookingDetails();

        VandeExpress v2 = new VandeExpress();

        System.out.println("---------------");
        System.out.println("-----------------");

        v2.passengerName = "vijaya";
        v2.age = 22;
        v2.source = "HYD";
        v2.destination = "Chennai";
        v2.numberofTickets = 5;
        
        System.out.println();
        v2.bookTicket();
        v2.displayBookingDetails();

        VandeExpress.ticketCounter();
    }
}