package com.classmethods;

public class Communication {
	public static void main(String[] args) {
		Communication.call("Anushka", "Rama");
		Communication.call("Rashmika", "Bhema");
	}

	private static void call(String heroine, String hero) {
		System.out.println("heroine" + heroine + "is continuously taking on mobile with" + hero);
	}
}