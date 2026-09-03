//2. Write a Java Program to Swap the two Variables values Using BitWise Operators

package com.javaoperators;

public class BitwiseOp {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;

		a = a ^ b;
		b = b ^ a;
		a = a ^ b;

		System.out.println("afetr swapping a value" + a);
		System.out.println("afetr swapping b value" + b);

	}

}
