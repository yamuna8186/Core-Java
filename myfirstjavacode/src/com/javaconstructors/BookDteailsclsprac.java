package com.javaconstructors;

public class BookDteailsclsprac {

	int bookId;
	String bookName;
	double price;
	String publisher = "Pearson";

	BookDteailsclsprac() {
		System.out.println("No arg constructor");

		bookId = 101;
		bookName = "Java";
		price = 500;
	}

	BookDteailsclsprac(int bookId, String bookName, double price) {
		System.out.println("Arg constructor");

		this.bookId = bookId;
		this.bookName = bookName;
		this.price = price;
	}

	public static void main(String[] args) {

		BookDteailsclsprac b1 = new BookDteailsclsprac();

		b1.display();

		BookDteailsclsprac b2 = new BookDteailsclsprac();

		b2.bookId = 102;
		b2.bookName = "SQL";
		b2.price = 400;

		b2.display();

		BookDteailsclsprac b3 = new BookDteailsclsprac(103, "Spring", 600);

		b3.display();
	}

	void display() {

		System.out.println("Book ID: " + bookId);
		System.out.println("Book Name: " + bookName);
		System.out.println("Price: " + price);
		System.out.println("Publisher: " + publisher);
		System.out.println("-------------------------");
	}
}