package com.javaintro;

public class LibraryTask {
	
	 int bookId;
	 String booktitle;
	 String authorName;
	 int availablecopies;
	 int issueBooks;
	 int remain;
	 
	 static String LibraryName;
	 static String LibrarianName;

	void  displayBookdetails() {
		System.out.println("Book Id is:" +bookId);
		System.out.println("Book Title is:" +booktitle);
		System.out.println("Book Author Name is:" +authorName);
		System.out.println("Availablecopies is:" +availablecopies);
		issueBook();
		
	 }
	
	void issueBook() {
		remain = availablecopies - issueBooks;
		System.out.println("IssueBook:"+issueBooks);
		System.out.println("Remaining Books:"+remain);
		
	}
	
	static void displayLibraryDetails(){
		changeLibrarian();
		System.out.println("LibraryName :" +LibraryName);
		System.out.println("LibrarianName :" +LibrarianName);
	}
	
	static void changeLibrarian(){
		LibrarianName = "Ruchitha";
	}
	public static void main(String[] args) {
		
		System.out.println("*************LIBRARY BOOK DETAILES**********");
		
		System.out.println();
		
		System.out.println("***First BookDetailes***");
		LibraryName = "Vcube";
		LibrarianName = "Sravani";
		
		LibraryTask l1 = new LibraryTask();
		l1.bookId = 101;
		l1.booktitle = "java";
		l1.authorName = "Srikanth";
		l1.availablecopies = 19;
		l1.issueBooks =3;
		displayLibraryDetails();
		l1.displayBookdetails();
		System.out.println();
		
		System.out.println("***second Book Detailes***");
		LibraryTask l2 = new LibraryTask();
		l2.bookId = 102;
		l2.booktitle = "MySql";
		l2.authorName = "Vishwanath";
		l2.availablecopies = 25;
		l2.issueBooks =5;
		displayLibraryDetails();
		l2.displayBookdetails();
		System.out.println();
		System.out.println();
		
		
		System.out.println("**************************************************");
		
		
	}

}
