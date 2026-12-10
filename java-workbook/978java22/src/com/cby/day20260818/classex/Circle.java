package com.cby.day20260818.classex;

public class Circle {
	public double radius = 0;

	public void program(double radius) {
		this.radius = radius;
		System.out.println("넓이: " + (this.radius * this.radius * 3.14));
	}

	public static void main(String[] args) {
		Circle c = new Circle();

		c.program(5.3);

	}

}
