package com.javaintro;

public class Student1 {

	int studentId;
	String studentName;
	int englishmarks;
	int telugumarks;
	int hindimarks;
	int totalMarks;
	float percentage;
	static String collegename;

	void calculateTotal() {
		totalMarks = englishmarks + telugumarks + hindimarks;
		System.out.println("TotalMarks:" + totalMarks);
	}

	void calculatepercentage() {
		percentage = totalMarks / 3;
		System.out.println("Percentage:" + percentage);
	}

	void displaystudent() {
		System.out.println("CollegeName:" + collegename);
		System.out.println("StudentId:" + studentId);
		System.out.println("StudentName:" + studentName);
		System.out.println("EnglishMarks:" + englishmarks);
		System.out.println("TeluguMarks:" + telugumarks);
		System.out.println("HindiMarks:" + hindimarks);
		calculateTotal();
		calculatepercentage();

	}

	public static void main(String[] args) {
		System.out.println("*********College Students Info**********");
		System.out.println();
		System.out.println("*******First student**************");
		Student1 s1 = new Student1();

		collegename = "abcd";
		s1.studentId = 101;
		s1.studentName = "yamuna";
		s1.englishmarks = 95;
		s1.telugumarks = 99;
		s1.hindimarks = 90;

		s1.displaystudent();
		System.out.println("-------------------end details---------------------");
		System.out.println();

		System.out.println();

		System.out.println("*********second student**********");
		
		Student1 s2 = new Student1();

		collegename = "abcd";
		s2.studentId = 102;
		s2.studentName = "vijaya";
		s2.englishmarks = 85;
		s2.telugumarks = 89;
		s2.hindimarks = 80;

		s2.displaystudent();
		System.out.println("----------end details--------------");

	}

}
