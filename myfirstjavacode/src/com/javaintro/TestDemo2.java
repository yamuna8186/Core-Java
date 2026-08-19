package com.javaintro;

public class TestDemo2 {

	static void method1() {
		System.out.println("method1 called !");
	}

	static void method2() {
		System.out.println("method2 called !");
	}

	void method3() {
		System.out.println("method3 called !");
	}

	void method4() {
		System.out.println("method4 called !");
	}

	public static void main(String[] args) {
		System.out.println("main method started..!");
		method1();
		method2();
		TestDemo2 t2 = new TestDemo2();
		t2.method3();
		t2.method4();
		System.out.println("main method ended..!");
	}

}
