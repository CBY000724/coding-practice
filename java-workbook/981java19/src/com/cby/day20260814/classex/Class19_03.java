package com.cby.day20260814.classex;
class Temp{
	public static double change(double a) {
		return (a * 1.8) + 32;
	}
}


public class Class19_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("섭씨 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		
		double tempa = Temp.change(c);
		System.out.println(tempa);
		
		sc.close();
		

	}

}
