package com.javaintro;

public class TestDemo1 {
	
	static int a=10;
	static {
		System.out.println("static method called...");
	}

	public static void main(String[] args) {
			System.out.println("main method started..!" + a);
	}
	
	static {
		System.out.println("static method called1");
	}

}


