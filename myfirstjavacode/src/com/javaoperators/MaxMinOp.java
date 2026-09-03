package com.javaoperators;

public class MaxMinOp {

	public static void main(String[] args) {
		int a = 100;
		int b = 200;
		int c = 300;
		
//		if (a >= b && a >= c) {
//			System.out.println("in first,second and third numbers Largest is : " + a);
//		}else if (b >= a && b >= c) {
//			System.out.println("in first,second and third numbers Largest is Largest is : " + b);
//		}else {
//			System.out.println("in first,second and third numbers Largest is Largest is : " + c);
//		}
		
		int max = (a>b)?((a<b)?a:c):((b>c)?b:c);
		System.out.println("The max value is:"+max);
		
		int min = (a<b)?((a<b)?a:c):((b<c)?b:c);
		System.out.println("the min number is:"+min);
		
		int min1= (a<b)?a:b;
		System.out.println("the min number is:"+min1);
		
	}

}
