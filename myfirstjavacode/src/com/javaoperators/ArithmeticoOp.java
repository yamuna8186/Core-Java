//1. Write a Java Program to Swap two variables data using Arithmetic operators and using Temporary Variable
//
//Ex:- a=10,
//        b= 20
//
//
//Output :- 
//
//a=20,
//b= 10
//

package com.javaoperators;

import java.util.Scanner;

public class ArithmeticoOp {

//	public static void main(String[] args) {
//
//		int a = 10;
//		int b = 20;
//
//		a = a + b;
//		b = a - b;
//		a = a - b;
//		System.out.println("afetr swapping a value" + a);
//		System.out.println("afetr swapping b value" + b);
//		System.out.println("______________________________");
//
//		a = 10;
//		b = 20;
//
//		int temp = a;
//		a = b;
//		b = temp;
//		System.out.println("after swapping a value" + a);
//		System.out.println("after swapping b value" + b);
//	}

//	    public static void main(String[] args) {
//	        Scanner scanner = new Scanner(System.in);
//	        
//	        System.out.print("enter minutes:");
//	        int totalMinutes = scanner.nextInt();
//	        
//	        int hours = totalMinutes / 60;
//	        
//	        int remainingMinutes = totalMinutes % 60;
//	        
//	        System.out.println(totalMinutes + " total_mins " + hours + " hrs " + remainingMinutes + " mins");
//	        
//	        scanner.close();
//	    }
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//
//		System.out.println("enter a number");
//		int num = sc.nextInt();
//
	////		int firstnum = num % 10;
//		int firstnum = num / 10;
//		System.out.println("the fisrt number is:" + firstnum);
//		sc.close();
//	}

//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//
//		System.out.println("enter a number");
//		int num = sc.nextInt();
//
//		int firstnum = num / 100;
//		int secondnum = (num / 10) % 10;
//		int thirdnum = num % 10;
//		
//		int sum = firstnum + secondnum + thirdnum;
//		System.out.println("the sum of number is:" + sum);
//		sc.close();
//	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter a number");
		int num = sc.nextInt();

		int firstnum = num / 100;
		int secondnum = (num / 10) % 10;
		int thirdnum = num % 10;
		
		int sum = firstnum + secondnum*10 + thirdnum*100;
		System.out.println("the sum of number is:" + sum);
		sc.close();
	}


}
