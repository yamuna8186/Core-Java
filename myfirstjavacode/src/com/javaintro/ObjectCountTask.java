package com.javaintro;

public class ObjectCountTask {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method");
	}

	static int n = 0;

	{
		n = n + 1; // or n++
	}

	public static void main(String[] args) {
		ObjectCountTask t1 = new ObjectCountTask();
		System.out.println(t1);

		ObjectCountTask t2 = new ObjectCountTask();
		System.out.println(t2);

		ObjectCountTask t3 = new ObjectCountTask();
		System.out.println(t3);
		
		System.out.println("objects count:" + n);

		t1 = null;
		t3 = null;

		System.gc();

	}

}
