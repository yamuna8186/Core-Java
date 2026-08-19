package com.languagefundamentals;

public class Courier {

    // Instance variables
    String customerName;
    int courierId;
    String source;
    String destination;
    double weight;
    double deliveryAmount;

    static int totalcouriers;
    static double totalweight;
    static double totalAmountCollected;
    static double priceperkg = 100;

    static {
        System.out.println("Welcome to Quickship Courier!");
    }

    void bookcourier() {

        deliveryAmount = weight * priceperkg;

        totalcouriers++;
        totalweight = totalweight + weight;
        totalAmountCollected = totalAmountCollected + deliveryAmount;

        System.out.println("Courier booked successfully!");
    }

    void displayCourierDetails() {

        System.out.println("\n----- Courier Details -----");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Courier ID : " + courierId);
        System.out.println("Source : " + source);
        System.out.println("Destination : " + destination);
        System.out.println("Weight : " + weight + " kg");
        System.out.println("Delivery Amount : Rs." + deliveryAmount);
    }

    static void displayTodayscollection() {

        System.out.println("\n===== Today's Collection =====");
        System.out.println("Total Couriers Booked : " + totalcouriers);
        System.out.println("Total Weight : " + totalweight + " kg");
        System.out.println("Total Amount Collected : Rs." + totalAmountCollected);
    }

    public static void main(String[] args) {

        Courier c1 = new Courier();

        c1.customerName = "Yamuna";
        c1.courierId = 101;
        c1.source = "Hyderabad";
        c1.destination = "Vijayawada";
        c1.weight = 5.3;

        c1.bookcourier();
        c1.displayCourierDetails();


        Courier c2 = new Courier();

        c2.customerName = "Vijaya";
        c2.courierId = 102;
        c2.source = "Hyderabad";
        c2.destination = "Chennai";
        c2.weight = 8.7;

        c2.bookcourier();
        c2.displayCourierDetails();


        Courier.displayTodayscollection();
    }
}