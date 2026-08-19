package com.languagefundamentals;

public class Arithmetics {

	int result;
	public static void main(String[] args) {
		System.out.println("Arithmetic Operations:");
		System.out.println();
		Arithmetics a = new Arithmetics();
		a.addition(10, 20);
	}
	void addition(int a,int b) {
		result = a+b;
		System.out.println("Addition is:"+result);
		subtraction(result, 10);
	}
	void subtraction(int a, int b) {
		result = a-b;
		System.out.println("Subtraction is:"+result);
		multiplication(result, 2);

	}
	void multiplication(int a, int b) {
		result = a*b;
		System.out.println("Multiplication is:"+result);
		division(result, 5);

	}
	void division(int a, int b) {
		result = a/b;
		System.out.println("Division is:"+result);
		remainder(result, 3);
	}
	int remainder(int a, int b) {
		int results = a%b;
		System.out.println("Remainder is:"+results);
		return results;
		
	}
}
