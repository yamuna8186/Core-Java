//Create a Java program to implement an Employee Login Access System.
//Create a class Employee with the following fields: employeeName, salary, doorpower, blocked
//
//Initialize all the values using a parameterized constructor.
//Create a method checkAccess() that performs the following checks:
//› check whether the door has power or not using a logical/relational expression.
//› Check whether the employee is blocked or not.
//›The employee should get access only when the door has power and the employee is not blocked. 
// > Display the employee name, salary, door power status, blocked status, and the final access status.

package com.javaconstructors;

public class Employee {

	String employeeName;
	double salary;
	boolean doorpower;
	boolean blocked;

	Employee(String employeeName, double salary, boolean doorpower, boolean blocked) {
		this.employeeName = employeeName;
		this.salary = salary;
		this.doorpower = doorpower;
		this.blocked = blocked;
	}
	
	void checkAccess() {
		System.out.println(doorpower &! blocked);
	}
	
	
	void display(){
		System.out.println("----------------------------------------");
		System.out.println("Employee Name is:"+employeeName);
		System.out.println("Employee Salary is:"+salary);
		System.out.println("Door Power is:"+doorpower);
		System.out.println("Bolcked:"+blocked);
	}

	public static void main(String[] args) {
		
		Employee e = new Employee("yamuna", 50000, true, false);
		e.display();
		e.checkAccess();
		
		Employee e1 = new Employee("yamuna", 50000, false, true);
		e1.display();
		e1.checkAccess();
		
		Employee e2 = new Employee("yamuna", 50000, false, false);
		e2.display();
		e2.checkAccess();
		
		Employee e3 = new Employee("yamuna", 50000, true, true);
		e3.display();
		e3.checkAccess();
	}

}
