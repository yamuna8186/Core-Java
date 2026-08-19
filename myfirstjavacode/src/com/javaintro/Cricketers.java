package com.javaintro;

public class Cricketers {

	String cricketerName;
	int jerseyNo;
	int age;

	static String countryName;
	static String boardName;

	public static void main(String[] args) {
		System.out.println("welcome to indian cricketer");

		countryName = "India";
		boardName = "BCCI";
		System.out.println("*****player1*****");
		System.out.println("CountryName:" + countryName);
		System.out.println("CountryId is:" + boardName);

		Cricketers rohit = new Cricketers();
		rohit.jerseyNo = 45;
		rohit.cricketerName = "rohit sharma";
		rohit.age = 39;

		System.out.println("Cricketer Name:" + rohit.cricketerName);
		System.out.println("JerseyNo is:" + rohit.jerseyNo);
		System.out.println("Age:" + rohit.age);
		System.out.println("*****************");

		System.out.println("*****player2*****");
		System.out.println("CountryName:" + countryName);
		System.out.println("CountryId is:" + boardName);

		Cricketers vk = new Cricketers();
		vk.jerseyNo = 45;
		vk.cricketerName = "virat kohli";
		vk.age = 39;

		System.out.println("Cricketer Name:" + vk.cricketerName);
		System.out.println("JerseyNo is:" + vk.jerseyNo);
		System.out.println("Age:" + vk.age);
		System.out.println("*****************");

		System.out.println("*****player3*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers shubman = new Cricketers();
		shubman.jerseyNo = 77;
		shubman.cricketerName = "Shubman Gill";
		shubman.age = 26;

		System.out.println("Cricketer Name: " + shubman.cricketerName);
		System.out.println("JerseyNo is: " + shubman.jerseyNo);
		System.out.println("Age: " + shubman.age);
		System.out.println("*****************");

		// ***** player4 *****
		System.out.println("*****player4*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers shreyas = new Cricketers();
		shreyas.jerseyNo = 41;
		shreyas.cricketerName = "Shreyas Iyer";
		shreyas.age = 31;

		System.out.println("Cricketer Name: " + shreyas.cricketerName);
		System.out.println("JerseyNo is: " + shreyas.jerseyNo);
		System.out.println("Age: " + shreyas.age);
		System.out.println("*****************");

		// ***** player5 *****
		System.out.println("*****player5*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers rahul = new Cricketers();
		rahul.jerseyNo = 1;
		rahul.cricketerName = "KL Rahul";
		rahul.age = 34;

		System.out.println("Cricketer Name: " + rahul.cricketerName);
		System.out.println("JerseyNo is: " + rahul.jerseyNo);
		System.out.println("Age: " + rahul.age);
		System.out.println("*****************");

		// ***** player6 *****
		System.out.println("*****player6*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers rishabh = new Cricketers();
		rishabh.jerseyNo = 17;
		rishabh.cricketerName = "Rishabh Pant";
		rishabh.age = 28;

		System.out.println("Cricketer Name: " + rishabh.cricketerName);
		System.out.println("JerseyNo is: " + rishabh.jerseyNo);
		System.out.println("Age: " + rishabh.age);
		System.out.println("*****************");

		// ***** player7 *****
		System.out.println("*****player7*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers hardik = new Cricketers();
		hardik.jerseyNo = 33;
		hardik.cricketerName = "Hardik Pandya";
		hardik.age = 32;

		System.out.println("Cricketer Name: " + hardik.cricketerName);
		System.out.println("JerseyNo is: " + hardik.jerseyNo);
		System.out.println("Age: " + hardik.age);
		System.out.println("*****************");

		// ***** player8 *****
		System.out.println("*****player8*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers ravindra = new Cricketers();
		ravindra.jerseyNo = 8;
		ravindra.cricketerName = "Ravindra Jadeja";
		ravindra.age = 37;

		System.out.println("Cricketer Name: " + ravindra.cricketerName);
		System.out.println("JerseyNo is: " + ravindra.jerseyNo);
		System.out.println("Age: " + ravindra.age);
		System.out.println("*****************");

		// ***** player9 *****
		System.out.println("*****player9*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers jasprit = new Cricketers();
		jasprit.jerseyNo = 93;
		jasprit.cricketerName = "Jasprit Bumrah";
		jasprit.age = 32;

		System.out.println("Cricketer Name: " + jasprit.cricketerName);
		System.out.println("JerseyNo is: " + jasprit.jerseyNo);
		System.out.println("Age: " + jasprit.age);
		System.out.println("*****************");

		// ***** player10 *****
		System.out.println("*****player10*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers kuldeep = new Cricketers();
		kuldeep.jerseyNo = 23;
		kuldeep.cricketerName = "Kuldeep Yadav";
		kuldeep.age = 31;

		System.out.println("Cricketer Name: " + kuldeep.cricketerName);
		System.out.println("JerseyNo is: " + kuldeep.jerseyNo);
		System.out.println("Age: " + kuldeep.age);
		System.out.println("*****************");

		// ***** player11 *****
		countryName = "Australia";
		boardName = "acp";
		System.out.println("*****player11*****");
		System.out.println("CountryName: " + countryName);
		System.out.println("CountryId is: " + boardName);

		Cricketers mohammed = new Cricketers();
		mohammed.jerseyNo = 73;
		mohammed.cricketerName = "Mohammed Siraj";
		mohammed.age = 32;

		System.out.println("Cricketer Name: " + mohammed.cricketerName);
		System.out.println("JerseyNo is: " + mohammed.jerseyNo);
		System.out.println("Age: " + mohammed.age);
		System.out.println("*****************");

	}

}
