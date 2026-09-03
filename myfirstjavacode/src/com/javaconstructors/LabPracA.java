package com.javaconstructors;

public class LabPracA {
	
	{
		System.out.println("yamuna");
	}
	 
	LabPracA(){
		System.out.println("hi from parent");
	}
	
	LabPracA(int x){
		System.out.println(x+"hello");
	}
	public static void main(String[] args) {

	}

}
 class B extends LabPracA{
	 {
		 System.out.println("vijaya");
	 }
	 
	 B(){	
//		 super();
	 this(10,20);
//		super(10);
		 System.out.println("hi from child");
	 }
	 
	 B(int x, int y){
		 System.out.println(x+y+""+x+y);
	 }
	 
	 public static void main(String[] args) {
		 B b = new B();
	 }
	 
 }
 
 class C extends B{
	 {
		 System.out.println("navya");
	 }
	 C(){
		 this(35,5);
		 System.out.println("hi from super child");
	 }
	 
	 C(double t, float x){
		 System.out.println(x*t+"y"+t/x);
	 }
	 
	 public static void main(String[] args) {
		C c = new C();
	}
 }

//class LabPracA {
//	LabPracA(int x) {
//        System.out.println(x);
//    }
//
//    public static void main(String[] args) {
//    	LabPracA a = new LabPracA();
//    }
//}
 
// class A {
//	    A() {
//	        this(10);
//	        this(20);
//	    }
//
//	    A(int x) {
//	        System.out.println(x);
//	    }
//
//	    public static void main(String[] args) {
//	        A a = new A();
//	    }
//	}
 
// class A {
//	    A() {
//	        System.out.println("A");
//	    }
//
//	    A(int x) {
//	        System.out.println(x);
//	    }
//
//	    A(int x, int y) {
//	        this(x);
//	        System.out.println(y);
//	    }
//
//	    public static void main(String[] args) {
//	        new A(10, 20);
//	    }
//	}
 
// class A {
//	    {
//	        System.out.println("Yamuna");
//	    }
//
//	    A() {
//	        System.out.println("Parent");
//	    }
//	}
//
//	class B extends A {
//	    {
//	        System.out.println("Vijaya");
//	    }
//
//	    B() {
//	        this(10);
//	        System.out.println("Child");
//	    }
//
//	    B(int x) {
//	        super();
//	        System.out.println(x);
//	    }
//	}
//
//	class C extends B {
//	    {
//	        System.out.println("Navya");
//	    }
//
//	    C() {
//	        this(35, 5);
//	        System.out.println("Super Child");
//	    }
//
//	    C(double x, float y) {
//	        super();
//	        System.out.println(x * y);
//	    }
//
//	    public static void main(String[] args) {
//	        new C();
//	    }
//	}
 
// class A{
//	 A(){
//		 System.out.println("welcome");
//	 }
//	 public static void main(String[] args) {
//		A a = null;
//	}
// }
