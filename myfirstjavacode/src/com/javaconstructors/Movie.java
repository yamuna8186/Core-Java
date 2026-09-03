package com.javaconstructors;

public class Movie {
	
	String movieName;
	String language;
	double ticketPrice;
	
	Movie(String movieName,String language,double ticketPrice){
		this.movieName = movieName;
		this.language = language;
		this.ticketPrice = ticketPrice;
	}
	
	Movie(Movie m2,double ticketPrice){
		this.movieName = m2.movieName;
		this.language = m2.language;
		this.ticketPrice = ticketPrice;
		
	}
	void displayMovieDetails() {
		System.out.println("Movie Name is:"+movieName);
		System.out.println("Movie Language is:"+language);
		System.out.println("Movie Ticket Price is:"+ticketPrice);
		System.out.println("-------------------------------------");
	}
	
	public static void main(String[] args) {
		Movie m = new Movie("RRR","Telugu",350.0);
		m.displayMovieDetails();
		
		Movie m1 = new Movie(m,450.0);
		m1.displayMovieDetails();
	}

}
