package com.oops.basic;

public class Employee {
	String employeeName; //instances variables
	int employeeId; //instances variables
	double employeeSalary; //instances variables

	void getDetails() {
		System.out.println(employeeName);
		System.out.println(employeeId);
		System.out.println(employeeSalary);
	}
	
	String greeting(String message) {
		return employeeName+ " Wish You Happy " + message;
	}

}
