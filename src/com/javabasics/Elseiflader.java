package com.javabasics;

public class Elseiflader {
	public static void main(String[] args) {
		int age=1;
		if(age >=22 && age <=32) {
			System.out.println("eligible for marriage");
		}else if(age<22) {
			System.out.println("have some patience come when u reach 22");
		}else {
			System.out.println("u have lot of patience try ur best");
		}
		int range=40;
		if(range >=22 && range <=32) {
			System.out.println("In the range");
		}else if(range < 22) {
			System.out.println("below the range");
		}else {
			System.out.println("Not in range");
		}
		
	}

}
