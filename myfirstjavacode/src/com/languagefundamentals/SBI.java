package com.languagefundamentals;

import java.util.Scanner;

public class SBI {

    String name;
    long account;
    double balance;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SBI sender = new SBI();
        SBI receiver = new SBI();

        System.out.println("Enter Sender Customer Name:");
        sender.name = sc.next();

        System.out.println("Enter Sender Account Number:");
        sender.account = sc.nextLong();

        System.out.println("Enter Sender Current Balance:");
        sender.balance = sc.nextDouble();

        System.out.println("Enter Receiver Customer Name:");
        receiver.name = sc.next();

        System.out.println("Enter Receiver Account Number:");
        receiver.account = sc.nextLong();

        System.out.println("Enter Receiver Current Balance:");
        receiver.balance = sc.nextDouble();

        System.out.println("Enter Deposit Amount:");
        double deposit = sc.nextDouble();

        System.out.println("Enter Withdrawal Amount:");
        double withdrawal = sc.nextDouble();

        System.out.println("Enter Transfer Amount:");
        double transferAmount = sc.nextDouble();

        System.out.println("Enter Loan Amount:");
        double loan = sc.nextDouble();

        System.out.println("Enter Interest Rate:");
        double rate = sc.nextDouble();

        System.out.println("Enter Loan Duration in Years:");
        int years = sc.nextInt();

        accountDetails(sender.name, sender.account);
        sender.balanceDetails(sender.balance, deposit, withdrawal);

        transfer(sender, receiver, transferAmount);

        loanDetails(loan, rate, years);

    }

    static void accountDetails(String name, long account) {

        System.out.println("Customer Name: " + name);
        System.out.println("Account Number: " + account);
        System.out.println("********************************");
    }

    void balanceDetails(double balance, double deposit, double withdrawal) {

        double finalBalance = balance + deposit - withdrawal;

        this.balance = finalBalance;

        System.out.println("Account Balance: " + balance);
        System.out.println("Deposit Amount: " + deposit);
        System.out.println("Withdrawal Amount: " + withdrawal);
        System.out.println("Final Balance: " + finalBalance);
    }

    static void transfer(SBI sender, SBI receiver, double transferAmount) {

        if (transferAmount <= 0) {

            System.out.println("Invalid Transfer Amount");

        } else if (transferAmount > sender.balance) {

            System.out.println("Insufficient Balance");

        } else {

            sender.balance = sender.balance - transferAmount;
            receiver.balance = receiver.balance + transferAmount;

            System.out.println("TRANSFER DETAILS");
            System.out.println("Sender Name: " + sender.name);
            System.out.println("Sender Account: " + sender.account);
            System.out.println("Receiver Name: " + receiver.name);
            System.out.println("Receiver Account: " + receiver.account);
            System.out.println("Transfer Amount: " + transferAmount);
            System.out.println("Sender Balance After Transfer: " + sender.balance);
            System.out.println("Receiver Balance After Transfer: " + receiver.balance);
            System.out.println("Transfer Successful");
            System.out.println("********************************");

        }
    }

    static void loanDetails(double loan, double rate, int years) {

        double interest = loan * rate * years / 100;
        double total = loan + interest;

        System.out.println("LOAN DETAILS");
        System.out.println("Loan Amount: " + loan);
        System.out.println("Interest Rate: " + rate);
        System.out.println("Loan Duration: " + years + " Years");
        System.out.println("Interest: " + interest);
        System.out.println("Total Payable: " + total);
    }
}