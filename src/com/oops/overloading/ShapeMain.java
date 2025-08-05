package com.oops.overloading;

public class ShapeMain { // Example for Method Overloading
	public static void main(String[] args) {
		Shape shape = new Shape();
		shape.area(5);
		System.out.println();
		shape.area(10.55f);
		int rect = (int) shape.area(5, 215);
		double triangle = shape.area(12, 85874);
		System.out.println(rect);
		System.out.println();
		System.out.println(triangle);

	}
}
