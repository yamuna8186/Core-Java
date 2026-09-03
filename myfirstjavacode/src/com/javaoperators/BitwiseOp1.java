package com.javaoperators;

public class BitwiseOp1 {

	public static void main(String[] args) {
		int a = 17;
//		if (a % 2 == 0) {
//		if((a & 1) == 0) {
//			System.out.println("number Even Number");
//		}else {
//			System.out.println("number Odd Number");
//		}
//
		boolean y = ((a & 1) == 0);
		System.out.println("the number is even:" + y);

	}
}
