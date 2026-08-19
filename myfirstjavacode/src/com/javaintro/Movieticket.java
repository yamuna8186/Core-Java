package com.javaintro;

public class Movieticket {
	
	String movieName;
	int seatNumber;
	String status;
	static String theatreName;
	
	void bookTicket(){
		status = "Booked";
		System.out.println("Booking Status:" +status);
		System.out.println(seatNumber+ "-->Ticket Booked Successfully!!");
	}
	void cancelTicket() {
		status = "cancelled";
		System.out.println("Booking status:" +status);
		System.out.println(seatNumber+"-->Ticket Cancelled Successfully");
	}
	void displayTicketDetails() {
		System.out.println("Movie Name:"+movieName);
		System.out.println("Seat Number:" +seatNumber);
	}
	static void changeTheatreName() {
		theatreName = "PVP";
	}
	void displayTheatreName() {
		System.out.println("THEATRE NAME:" +theatreName);
		displayTicketDetails();
	}
	public static void main(String[] args) {
		
		Movieticket m = new Movieticket();
		theatreName = "Vishwanath";
		changeTheatreName();
		m.movieName = "Kanchana";
		m.seatNumber = 101;
		m.displayTheatreName();
		m.bookTicket();
		System.out.println();
		
		
		Movieticket m1 = new Movieticket();
		m1.movieName = "Kanchana2";
		m1.seatNumber = 195;
		m1.displayTheatreName();
		m1.cancelTicket();
		
		System.out.println();
		
	}

}
