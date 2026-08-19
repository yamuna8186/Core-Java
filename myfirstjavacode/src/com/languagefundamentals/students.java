package com.languagefundamentals;

import java.util.Scanner;

//with parameters and no return type

public class students {
	
//	Student Details
//	Student Marks
//	Student Address
//	Student Registration
//	Course Details
//	College Details
//	Teacher Details
//	Student Total Marks
//	Student Average Marks
//	Student Percentage
//  Student Grade
	
	public static void main(String[] args) {
		students t = new students();
		Scanner sc = new Scanner(System.in);
		 System.out.println("enter student ID:");
		 int sid = sc.nextInt();
		 
		 System.out.println("enter student Name:");
		 String sname = sc.next();
		 
		 System.out.println("enter student age:");
		 int sage = sc.nextInt();
		 
		 System.out.println("enter Student Address:");
		 String saddress = sc.next();
		 
		 System.out.println("enter Registration number:");
		 long sregno = sc.nextLong();
		 
		 System.out.println("enter student Father name:");
		 String sfname = sc.next();
		 
		 System.out.println("enter student Mother Name:");
		 String smname = sc.next();
		 
		 System.out.println("enter Student joined which course:");
		 String scourse = sc.next();
		 
		 System.out.println("enter student course fee:");
		 long sfee = sc.nextLong();
		 
		 System.out.println("enter student course duration:");
		 byte sdurstion = sc.nextByte();
		 
		 System.out.println("enter college Name:");
		 String scollegename = sc.next();
		 
		 System.out.println("enter college address:");
		 String scollegeadd = sc.next();
		 
		 System.out.println("enter teacher name:");
		 String steachername = sc.next();
		 
		 System.out.println("enter which subject teacher teaching:");
		 String steachsub = sc.next();
		 
		 System.out.println("enter student obtained marks:");
		 double sobtained = sc.nextDouble();
		 
		 System.out.println("enter how many subjects:");
		 short ssub = sc.nextShort();
		 
		 System.out.println("enter stubent Total Marks:");
		 Integer stotal = sc.nextInt();
		 
		 double savg = sobtained/ssub;
		 double spercent = (sobtained/stotal)*100;
		 
		 System.out.println("enter student grade:");
		 String sgrade = sc.next();
		 
		 studentdetails(sid, sname,sage);
		 t.studentAddress(saddress);
		 t.studentregistrationDetails(sregno, sfname, smname);
		 collegedetails(scollegename, scollegeadd);
		 t.coursedetails(scourse, sfee, sdurstion, ssub);
		 t.teacherdetails(steachername, steachsub);
		 marksdeatails(sobtained, savg, spercent, sgrade);
	}
	
	static void studentdetails(int a, String name,int age) {
		System.out.println("student Id:"+a);
		System.out.println("student Name:"+name);
		System.out.println("student age:"+age);

	}
	
	void studentAddress(String address) {
		System.out.println("Student Address:"+address);
	}
	
	void studentregistrationDetails(long regno, String fname, String mname) {
		System.out.println("Student Registration Number:"+regno);
		System.out.println("Student Father Name:"+fname);
		System.out.println("Student Mother Name:"+mname);
	}
	
	static void collegedetails(String clgname, String clgadd) {
		System.out.println("College Name:"+clgname);
		System.out.println("College Address:"+clgadd);
	}
	
	void coursedetails(String course, long fee,int duration,short subs) {
		System.out.println("Student Course name:"+course);
		System.out.println("Student Course fee:"+fee);
		System.out.println("Student Course Duration:"+duration);
		System.out.println("How mamy Subjects in this course:"+subs);
	}
	
	void teacherdetails(String tname, String tsub ) {
		System.out.println("Teacher Name:"+tname);
		System.out.println("Teaching Subject"+tsub);
	}
	
	static void marksdeatails(double obtain, double avg, Double per, String grade ) {
		System.out.println("Student obtained Marks:"+obtain);
		System.out.println("Student Average Marks:"+avg);
		System.out.println("Student Percentage:"+per);
		System.out.println("Student Grade:"+grade);
	}
	
	
}
