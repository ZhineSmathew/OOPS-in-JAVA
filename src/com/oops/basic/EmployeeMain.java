package com.oops.basic;

public class EmployeeMain {

	public static void main(String[] args) {
		Employee employee = new Employee();
		employee.employeeName = "Shine S";
		employee.employeeId = 1761;
		employee.employeeSalary = 2000;
		employee.getDetails();
		String result = employee.greeting("Married Life!");
		System.out.println(result);
		
		System.out.println();
		
		Employee employee1 = new Employee();
		employee1.employeeName = "Leo";
		employee1.employeeId = 1761;
		employee1.employeeSalary = 3000;
		employee1.getDetails();
		String result1 = employee1.greeting("Birthday Bro!");
		System.out.println(result1);

	}

}
