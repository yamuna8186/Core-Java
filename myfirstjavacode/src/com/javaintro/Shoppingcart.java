package com.javaintro;

public class Shoppingcart {
	int items;
	double totalAmount;
	String orderplaced;
	static String website;
	static String itemname;
	static int quantity;
	static double price;

	void addItem() {
		System.out.println("----------Above items are added to Cart!!--------");
	}

	void placeorder() {
		System.out.println("--------Order Placed Successfully!!----------");
	}

	void displayCart() {
		totalAmount = price * quantity;
		displaywebsite();
		System.out.println("Number of Items:"+items);
		System.out.println("Item Name(Quantity):"+itemname);
		addItem();
		System.out.println("Total Amount:"+ totalAmount);
		System.out.println("Order Status:"+orderplaced);
	}

	static void changeWebsite() {
		website = "Dominos";
	}

	static void displaywebsite() {
		System.out.println("Website Name:"+website);
	}

	public static void main(String[] args) {
		website = "Pizza Hunt";
		changeWebsite();
		Shoppingcart s = new Shoppingcart();
		s.items = 3;
		itemname ="chicken pizza \n\t\t\t coke \n\t\t\t chinken kfc";
		itemname ="chicken pizza(1) \n\t\t\t coke(2) \n\t\t\t chinken kfc(2)";
		price = 450;
		quantity = 5;
		s.orderplaced = "Ordered";
		s.displayCart();
		s.placeorder();
		System.out.println();
		
		Shoppingcart s1 = new Shoppingcart();
		s1.items = 3;
		itemname ="cheese pizza \n\t\t\t french fries \n\t\t\t noodles \n\t\t";
		itemname ="cheese pizza(2) \n\t\t\t french fries(3) \n\t\t\t noodles(2) \n\t\t";
		price = 550;
		quantity = 7;
		s1.orderplaced = " Not Yet Ordered";
		s1.displayCart();
		System.out.println();

	}

}
