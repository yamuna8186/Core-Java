package com.javaconstructors;

public class Employeeclsprac {

	String ename;
	String companyName;
	double salary;

	Employeeclsprac() {
		System.out.println("No arg constructor");

		ename = "Yamuna";
	}

	Employeeclsprac(String ename,String companyName,double salary) {
		System.out.println("Arg constructor");

		this.ename = ename;
		this.companyName = companyName;
		this.salary = salary;
	}
	
	void method(String ename,String companyName,double salary) {
		this.ename = ename;
		this.companyName = companyName;
		this.salary = salary;
	}
	public static void main(String[] args) {

		Employeeclsprac e1 = new Employeeclsprac();

		e1.ename = "Vijaya";

		e1.display();

		Employeeclsprac e2 = new Employeeclsprac();

		e2.display();
		
		Employeeclsprac e3 = new Employeeclsprac("chinni","tcs",56789.0);
		e3.display();
		

//		e1.method("Navya","infosys",25000);
//
//		e1.display();
	}

	void display() {

		System.out.println("Employee Name: " + ename);
		System.out.println("company Name: " + companyName);
		System.out.println("salary:"+salary);
		System.out.println("-------------------------");
	}
}