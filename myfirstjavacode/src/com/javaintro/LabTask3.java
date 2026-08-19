package com.javaintro;

public class LabTask3 {
	 static int amount= 100;;
	static int cost = 7;
	static void main() {
		int pencils = amount/cost;
		System.out.println("how many he will get pencils:" +pencils +"pencils");
	}
	static void main1() {
		int remain = amount%cost;
		System.out.println("remaining money:"+remain + "rupees" );
	}
	
	public static void main(String[] args) {
		System.out.println("He go to shop to buy pencils with 100 rupees");
		System.out.println("each pencils cost is 7 rupees");
		main();
		main1();
		System.out.println("he write his work with pencil");
	}

}
