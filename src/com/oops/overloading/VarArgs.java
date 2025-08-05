package com.oops.overloading;

public class VarArgs {

	static public void main(String[] args) {
		sum(2,5); // Give A0 value
		sum(90, 80, 50);
		sum(100, 820, 050, 541);
		sum(90, 80, 50);
	}

	static void sum(int x, int y) {
		System.out.println(x * y);
	}

	static void sum(int... marks) { // is also an array
		int sum = 0;
		for (int mark : marks) {
			sum += mark;
		}
		System.out.println(sum);

	}

}
