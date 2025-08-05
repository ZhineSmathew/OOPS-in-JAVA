package com.oops.basic;

public class Student {

	String studentName;
	String studentAddress;

	public Student(String studentName, String studentAddress) {
		super();
		this.studentName = studentName;
		this.studentAddress = studentAddress;
	}

	void getDetails() {
		System.out.println("Name " + studentName);
		System.out.println("Address " + studentAddress);
	}

}
