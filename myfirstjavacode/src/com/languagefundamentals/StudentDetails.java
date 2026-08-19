package com.languagefundamentals;

public class StudentDetails {
	
	Integer studentId;
	String studentName;
	Character gender; 
	String branchName;
	String collegeName;
	
	void main() {
		System.out.println("-------Student Details-------");
		System.out.println("Student id is:" +studentId);
		System.out.println("Student Name is:"+studentName);
		System.out.println("Gender is:"+gender);
		System.out.println("Branch Name is:"+branchName);
		System.out.println("College Name is:"+collegeName);
	}
	void main2() {
		StudentDetails s = new StudentDetails();
		System.out.println();
		s.studentId = 101;
		s.studentName ="yamuna";
		s.gender = 'F';
		s.branchName = "cse";
		s.collegeName = "abcd";
		s.main();
	}

	public static void main(String[] args) {
		StudentDetails s = new StudentDetails();
		s.studentId = 101;
		s.studentName ="yamuna";
		s.gender = 'F';
		s.branchName = "cse";
		s.collegeName = "abcd";
		s.main();
		s.main2();
	}

}
