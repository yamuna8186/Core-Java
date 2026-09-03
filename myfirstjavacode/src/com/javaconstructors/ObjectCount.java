package com.javaconstructors;


public class ObjectCount {
	
	static int n = 0;

	ObjectCount(){
		n = n + 1; // or n++
	}

	public static void main(String[] args) {
		ObjectCount t1 = new ObjectCount();

		ObjectCount t2 = new ObjectCount();

		ObjectCount t3 = new ObjectCount();
		
		ObjectCount t4 = new ObjectCount();

		ObjectCount t5 = new ObjectCount();

		
		System.out.println("objects count:" + n);


	}

}
