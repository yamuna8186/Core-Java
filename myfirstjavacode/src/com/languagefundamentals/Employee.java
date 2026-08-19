package com.languagefundamentals;

public class Employee {
	
	String employeeName;
	Integer employeeId;
	String designation;
	String department;
	Integer salary;
	String remoteLocation;
	String promote;
	String location;
	
	static String companyName = "Suntech Solutions";
	static String companyLocation = "Hi-Tech city";
	
	static {
		System.out.println("Welcome to SunTech Solutions! Employee HRMS Portal");
	}
	
	void displayEmployeeDetails() {
		System.out.println();
		System.out.println("Employee Name:"+employeeName);
		System.out.println("Employee Id:"+employeeId);
		System.out.println("In Which company :"+companyName);
		System.out.println("In which Location:"+companyLocation);
		System.out.println("Employee Designation:"+designation);
		System.out.println("Employee Department:"+department);
		System.out.println("Employee Salary:"+salary);
		System.out.println("Employee remoteLocation:"+remoteLocation);
	}
	void promoteEmployee() {
		 System.out.println("Promote to current Position "+designation+"...to..."+promote  );
	 }
	void updatesalary() {
		salary = salary + 5000;
		System.out.println("Employee Updated Salary:"+salary);
	}
	void updateEmpLoyeeLocation() {
		System.out.println("Update Employee Location:"+location);
	}
	public static void main(String[] args) {
		Employee e = new Employee();
		e.employeeName = "yamuna";
		e.employeeId = 101;
		e.designation = "Tester";
		e.department = "Testing";
		e.salary = 25000;
		e.remoteLocation = "Vij";
		e.promote = "Developer";
		e.location = "Hyd";
		
		e.displayEmployeeDetails();
		e.promoteEmployee();
		e.updatesalary();
		e.updateEmpLoyeeLocation();
	}

}
