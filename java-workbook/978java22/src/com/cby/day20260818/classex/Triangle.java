package com.cby.day20260818.classex;

public class Triangle {
	public double a = 0;
	public double b = 0;

	public void program(double a, double b) {
		this.a = a;
		this.b = b;
		System.out.println("넓이: " + (this.a * this.b / 2));
	}

	public static void main(String[] args) {
		Triangle t = new Triangle();
		t.program(3, 5);

	}

}
