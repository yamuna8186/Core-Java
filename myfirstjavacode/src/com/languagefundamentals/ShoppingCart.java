package com.languagefundamentals;

import java.util.Scanner;

public class ShoppingCart {
	
	static String storeName = "Dmart";
	
//	public static void main(String[] args) {
//	
//		ShoppingCart s = new ShoppingCart();
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println("Store Name  "+storeName);
//
//		
//		System.out.println("enter Customer Name :");
//		String customerName = sc.next();
//		
//		System.out.println("enter Product Name:");
//		String productName = sc.next();
//		
//		System.out.println("enter price");
//		double price = sc.nextDouble();
//		
//		System.out.println("enter quantity");
//		double quantity = sc.nextDouble();
//		double totalAmount = price * quantity;
//		
//		System.out.println("enter discount:"+"percentage");
//		double discount = sc.nextDouble();
//		
//		double discount1 = totalAmount * (discount/100);
//		double finalAmount = totalAmount - discount1;
//		
//		s.displaycart(customerName);
//		s.addproduct(productName, price, quantity, totalAmount);
//		s.calculateTotal(discount1,finalAmount);
//	void addproduct(String pname , double pr, double qty, double totalamount ) {
//		System.out.println("Product Name is:"+pname);
//		System.out.println("price is:"+pr);
//		System.out.println("quantity is:"+qty);
//		System.out.println("Total Amount is:"+totalamount);
//	}
//	void calculateTotal(double discount1, double finalamount) {
//		System.out.println("Discount is:"+discount1);
//		System.out.println("Final Amount is:"+finalamount);
//	}
//	void displaycart(String cusname) {
//		System.out.println("Customer Name:"+cusname);
//		
//	}
//	**************************************************************************************************************
	
//	    String customerName;
//	    String productName;
//	    double price;
//	    int quantity;
//	    double finalAmount;
//
//	    
//	    public static void main(String[] args) {
//
//	        ShoppingCart cart1 = new ShoppingCart();
//	        
//	        System.out.println("Store Name    : " + storeName);
//
//	        cart1.customerName = "Yamuna";
//	        cart1.displaycart();
//	        cart1.addproduct("Laptop", 50000, 1);
//	        cart1.calculateTotal(10);
////	        cart1.displaycart();
//
//	        ShoppingCart cart2 = new ShoppingCart();
//	        cart2.customerName = "vijaya";
//	        cart2.displaycart();
//	        cart2.addproduct("Headphones", 2000, 2);
//	        cart2.calculateTotal(20);
////	        cart2.displaycart();
//	    }
//	    
//	    void addproduct(String pname, double pr, int qty) {
//	        productName = pname;
//	        price = pr;
//	        quantity = qty;
//	        System.out.println("Product Name  :"+pname);
//	        System.out.println("Price         :"+pr);
//	        System.out.println("Quantity      :"+qty);
////	        System.out.println("Product added successfully!");
//	    }
//
//	    void calculateTotal(double discount) {
//	        double totalPrice = price * quantity;
//	        finalAmount = totalPrice - (totalPrice * discount / 100);
//	        System.out.println("Final Amount  : " + finalAmount);
//	        System.out.println("Product added successfully!");
//	        
//	    }
//
//	    void displaycart() {
//	        System.out.println("\nCustomer Name : " + customerName);
////	        System.out.println("Product Name  : " + productName);
////	        System.out.println("Price         : " + price);
////	        System.out.println("Quantity      : " + quantity);
////	        System.out.println("Final Amount  : " + finalAmount);
//	    }

//***************************************************************************************************************************************************
	

	    String customerName;
	    String productName;
	    double price;
	    int quantity;
	    double finalAmount;

	    void addproduct(String pname, double pr, int qty) {
	        productName = pname;
	        price = pr;
	        quantity = qty;
	        System.out.println("Product added successfully!");
	    }

	    void calculateTotal(double discount) {
	        double totalPrice = price * quantity;
	        finalAmount = totalPrice - (totalPrice * discount / 100);
	    }

	    void displaycart() {
	        System.out.println("\nStore Name    : " + storeName);
	        System.out.println("Customer Name : " + customerName);
	        System.out.println("Product Name  : " + productName);
	        System.out.println("Price         : " + price);
	        System.out.println("Quantity      : " + quantity);
	        System.out.println("Final Amount  : " + finalAmount);
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        ShoppingCart cart1 = new ShoppingCart();

	        System.out.print("Enter customer name: ");
	        cart1.customerName = sc.nextLine();

	        System.out.print("Enter product name: ");
	        String pname1 = sc.nextLine();

	        System.out.print("Enter price: ");
	        double price1 = sc.nextDouble();

	        System.out.print("Enter quantity: ");
	        int qty1 = sc.nextInt();

	        System.out.print("Enter discount: ");
	        double discount1 = sc.nextDouble();

	        cart1.addproduct(pname1, price1, qty1);
	        cart1.calculateTotal(discount1);
	        cart1.displaycart();

	        sc.nextLine();

	        ShoppingCart cart2 = new ShoppingCart();

	        System.out.print("\nEnter customer name: ");
	        cart2.customerName = sc.nextLine();

	        System.out.print("Enter product name: ");
	        String pname2 = sc.nextLine();

	        System.out.print("Enter price: ");
	        double price2 = sc.nextDouble();

	        System.out.print("Enter quantity: ");
	        int qty2 = sc.nextInt();

	        System.out.print("Enter discount: ");
	        double discount2 = sc.nextDouble();

	        cart2.addproduct(pname2, price2, qty2);
	        cart2.calculateTotal(discount2);
	        cart2.displaycart();

	    }
	
}
