package com.javaconstructors;

public class Classprac1 {

	int sid;
	String sname;
	String city = "hyd";

	Classprac1() {
		System.out.println("no arg constructor");
		sid = 100;
		sname = "yamuna";
	}

	Classprac1(int sid, String sname) {
		System.out.println("arg constructor");
		this.sid = sid;
		this.sname = sname;
	}

	public static void main(String[] args) {
		Classprac1 cd1 = new Classprac1();
		cd1.sid = 101;
		cd1.sname = "vijaya";
		cd1.method();

		Classprac1 cd2 = new Classprac1();
		cd2.method();

		Classprac1 cd3 = new Classprac1(103, "navya");
		cd3.method();

	}

	void method() {
		System.out.println("student id is:" + sid);
		System.out.println("student name is:" + sname);
		System.out.println("student city is:" + city);
		System.out.println("________________________________");
	}
}
