package com.cby.day20260818.classex;
//사각형 넓이 구하는 프로그램

class Rectangle {
	public double height = 20;
	public double width = 40;
	public void area() {
		System.out.println("넓이: " + height * width);
	}
	public void periphery() {
		System.out.println("둘레: " + (height * 2 + width * 2));
	}
	public Rectangle(int height, int width) {
		this.height = height;
		this.width = width;
	}
}

public class JavaClass07 {
//	public static double height = 20;
//	public static double width = 40;
//	public static void area() {
//		System.out.println("넓이: "+height*width);
//	}
//	public static void periphery() {
//		System.out.println("둘레: "+(height*2 + width*2));
//	}
//	public static double height2 = 20;
//	public static double width2 = 40;
//	public static void area2() {
//		System.out.println("넓이: "+height2*width2);
//	}
//	public static void periphery2() {
//		System.out.println("둘레: "+(height2*2 + width2*2));
//	}
//	public static double height3 = 20;
//	public static double width3 = 40;
//	public static void area3() {
//		System.out.println("넓이: "+height3*width3);
//	}
//	public static void periphery3() {
//		System.out.println("둘레: "+(height3*2 + width3*2));
//	}
	public static void main(String[] args) {
		Rectangle r = new Rectangle(30, 20);
		r.area();
		r.periphery();
		
		Rectangle r2 = new Rectangle(50, 30);
		r2.area();
		r2.periphery();
		
//		height = 30;
//		width = 20;
//		area();
//		periphery();
//		
//		height2 = 5;
//		width2 = 4;
//		area2();
//		periphery2();
//		
//		height3 = 7;
//		width3 = 9;
//		area3();
//		periphery3();
		
		
		
		
		
	}

}
