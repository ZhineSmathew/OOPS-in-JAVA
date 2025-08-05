package com.oops.inheritances;

public class InheritancesMain {

	public static void main(String[] args) {
		InEmployee employee = new InEmployee("Dan", 2541);
		InManager manager = new InManager("Sherin", 0021, 230.2);
		employee.getDetails();
		manager.getDetails();

	}

}
