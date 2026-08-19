package com.languagefundamentals;

public class Digitalwatch {

	String brandName;
	String watchType;
	int hours;
	int minutes;
	int seconds;
	double price;

	void displayTime() {
		System.out.println("what is the thime now?");
		System.out.println("the time is:" + hours + "hr:" + minutes + "min:" + seconds + "secs");
	}

	void displaywatchDetails() {
		System.out.println();
		System.out.println("the wacth details are:");
		System.out.println("the brand name of watch:" + brandName);
		System.out.println("which type of watch:" + watchType);
		System.out.println("the watch price is:" + price);
	}

	void updateHour() {
		hours = hours + 1;
		System.out.println("the time is updated to 1hr!!");
	}

	void updateMinutes() {
		minutes = minutes + 5;
		System.out.println("the minutes are updated to 5min!!");
	}

	void updatedTime() {
		System.out.println("the updated time is:" + hours + "hr:" + minutes + "min:" + seconds + "secs");
	}

	public static void main(String[] args) {
		Digitalwatch d = new Digitalwatch();

		d.brandName = "firebolt";
		d.watchType = "analog";
		d.hours = 10;
		d.minutes = 15;
		d.seconds = 19;
		d.price = 2000;
		d.displaywatchDetails();
		d.displayTime();
		d.updateHour();
		d.updateMinutes();
		d.updatedTime();

		System.out.println();
		Digitalwatch d1 = new Digitalwatch();

		d1.brandName = "fasttrack";
		d1.watchType = "analog";
		d1.hours = 12;
		d1.minutes = 20;
		d1.seconds = 30;
		d1.price = 2500;
		d1.displaywatchDetails();
		d1.displayTime();
		d1.updateHour();
		d1.updateMinutes();
		d1.updatedTime();

	}

}
