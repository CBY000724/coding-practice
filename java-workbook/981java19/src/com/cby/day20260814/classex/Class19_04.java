package com.cby.day20260814.classex;
class Calculation{
	public static int add(int a, int b) {
		return a + b;
	}
	public static int min(int a, int b) {
		return a - b;
	}
	public static int mul(int a, int b) {
		return a * b;
	}
	public static int div(int a, int b) {
		return a / b;
	}
}


public class Class19_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		int add = Calculation.add(a, b);
		int min = Calculation.min(a, b);
		int mul = Calculation.mul(a, b);
		int div = Calculation.div(a, b);
		
		System.out.println(add);
		System.out.println(min);
		System.out.println(mul);
		System.out.println(div);
		
		sc.close();

	}

}
