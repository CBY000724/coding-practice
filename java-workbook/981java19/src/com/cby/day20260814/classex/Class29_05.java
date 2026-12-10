package com.cby.day20260814.classex;
class MathProgram {
	public static double circle(double r) {
		return r * r * 3.14;
	}

	public static double triangle(double a, double b) {
		return a * b / 2.0;
	}

	public static double box(double a, double b) {
		return a * b;
	}
}
public class Class29_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("어떤 도형의 넓이를 구할지 입력: ");
		switch (sc.nextLine()) {
		case "삼각형":
			System.out.print("삼각형의 밑변 길이 입력: ");
			int a = Integer.parseInt(sc.nextLine());
			System.out.print("삼각형의 높이 입력: ");
			int b = Integer.parseInt(sc.nextLine());
			System.out.println(MathProgram.triangle(a, b));
			break;
		case "원":
			System.out.print("원의 반지름 입력: ");
			int r = Integer.parseInt(sc.nextLine());
			System.out.println(MathProgram.circle(r));
			break;
		case "사각형":
			System.out.print("사각형의 가로 길이 입력: ");
			int c = Integer.parseInt(sc.nextLine());
			System.out.print("사각형의 세로 길이 입력: ");
			int d = Integer.parseInt(sc.nextLine());
			System.out.println(MathProgram.box(c, d));
			break;
		default:
			System.out.println("삼각형, 원, 사각형 중에 하나만 입력");
			break;
		}
		
		sc.close();

	}

}
