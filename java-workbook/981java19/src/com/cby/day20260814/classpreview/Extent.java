package com.cby.day20260814.classpreview;
class ExtentProgram{
	public static double squareExtent(double a, double b) {
		return a * b;
	}
	public static double squareRound(double a, double b) {
		return a * 2 + b * 2;
	}
}

public class Extent {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("직사각형 높이 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("직사각형 폭 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		System.out.println("넓이: "+ExtentProgram.squareExtent(a,b));
		System.out.println("둘레: "+ExtentProgram.squareRound(a,b));
		
		sc.close();

	}

}
