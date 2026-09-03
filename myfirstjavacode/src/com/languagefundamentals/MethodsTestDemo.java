package com.languagefundamentals;

public class MethodsTestDemo {
	
	static int result;
	
	public static void main(String[] args) {
		System.out.println("Arithmetic Operations:");
		System.out.println();
		
		addition(10, 30);
	}
	static void addition(int a,int b) {
		result = a+b;
		System.out.println("Addition is:"+result);
		subtraction(result, 10);
	}
	static void subtraction(int a, int b) {
		result = a-b;
		System.out.println("Subtraction is:"+result);
		MethodsTestDemo a1 = new MethodsTestDemo();
		a1.multiplication(result, 2);

	}
	void multiplication(int a, int b) {
		result = a*b;
		System.out.println("Multiplication is:"+result);
		division(result, 5);

	}
	void division(int a, int b) {
		result = a/b;
		System.out.println("Division is:"+result);
	}
	
}