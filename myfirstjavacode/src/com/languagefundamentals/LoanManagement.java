package com.languagefundamentals;

import java.util.Scanner;

public class LoanManagement {

    String customerName;
    double LoanAmount;
    double interestRate;
    double Loantenure;

    double calculateInterest(double loanAmount, double interestRate) {
        double simpleInterest = (loanAmount * interestRate * Loantenure) / 100;
        return simpleInterest;
    }

    double calculateTotalAmount(double interest) {
        double totalpayable = LoanAmount + interest;
        return totalpayable;
    }

    double calculateMonthlyEMI(double totalAmount, double loanTenure) {
        double monthlyEMI = totalAmount / (loanTenure * 12);
        return monthlyEMI;
    }

    void displayLoanSummary(double interest, double totalpayable, double emi) {
    	System.out.println("----------------------------------------");
        System.out.println("             LOAN SUMMARY");
        System.out.println("----------------------------------------");
        System.out.println("Customer Name   : " + customerName);
        System.out.println("Loan Amount     : " + LoanAmount);
        System.out.println("Interest Rate   : " + interestRate + "%");
        System.out.println("Loan Tenure     : " + Loantenure + " years");
        System.out.println("Interest Amount : " + interest);
        System.out.println("Total payable    : " + totalpayable);
        System.out.println("Monthly EMI     : " + emi);
        System.out.println("----------------------------------------");

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LoanManagement lm1 = new LoanManagement();

        System.out.println("Enter details for Customer 1");

        System.out.print("Enter customer name: ");
        lm1.customerName = sc.next();

        System.out.print("Enter loan amount: ");
        lm1.LoanAmount = sc.nextDouble();

        System.out.print("Enter interest rate: ");
        lm1.interestRate = sc.nextDouble();

        System.out.print("Enter loan tenure in years: ");
        lm1.Loantenure = sc.nextDouble();

        double interest1 = lm1.calculateInterest(lm1.LoanAmount, lm1.interestRate);
        double totalAmount1 = lm1.calculateTotalAmount(interest1);
        double emi1 = lm1.calculateMonthlyEMI(totalAmount1, lm1.Loantenure);

        lm1.displayLoanSummary(interest1, totalAmount1, emi1);


        LoanManagement lm2 = new LoanManagement();

        System.out.println("\nEnter details for Customer 2");

        System.out.print("Enter customer name: ");
        lm2.customerName = sc.next();

        System.out.print("Enter loan amount: ");
        lm2.LoanAmount = sc.nextDouble();

        System.out.print("Enter interest rate: ");
        lm2.interestRate = sc.nextDouble();

        System.out.print("Enter loan tenure in years: ");
        lm2.Loantenure = sc.nextDouble();

        double interest2 = lm2.calculateInterest(lm2.LoanAmount, lm2.interestRate);
        double totalAmount2 = lm2.calculateTotalAmount(interest2);
        double emi2 = lm2.calculateMonthlyEMI(totalAmount2, lm2.Loantenure);

        lm2.displayLoanSummary(interest2, totalAmount2, emi2);

        sc.close();
    }
}