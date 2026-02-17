package com.classmethods;

public class Add {
	public static void main(String[] args) {
		Add.call(1,2,3);
	}

	private static void call(int a,int b ,int c ) {
		int add=a+b+c;
		System.out.println("sum:"+add);
	}

}
