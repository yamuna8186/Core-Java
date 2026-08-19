package com.javaintro;

public class ClsTask2 {
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method started");
	}


	public static void main(String[] args) {
		System.out.println("main method started");
		
		ClsTask2 t2 = new ClsTask2();
		System.out.println(t2);
		System.out.println(t2.hashCode());
		
		
		ClsTask2 t3 = new ClsTask2();
		System.out.println(t3);
		
		ClsTask2 t4 = new ClsTask2();
		System.out.println(t4);
		
		ClsTask2 t5 = new ClsTask2();
		System.out.println(t5);
		
		
		ClsTask2 t6 = new ClsTask2();
		System.out.println(t6);
	
		int i = 0X1dbd16a6;
		System.out.println(i);
		
		
		t2 = null;
		t5 = null;
		System.gc();
	}

}
