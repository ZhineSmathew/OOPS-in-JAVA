package com.oops.basic;

public class StudentMain {

	public static void main(String[] args) {
		Student student = new Student("Vishak", "Lane123");
		student.getDetails();
		Student student1 = new Student("Ramu", "Street123");
		student1.getDetails(); // no need for getDetails123()
	}
}
