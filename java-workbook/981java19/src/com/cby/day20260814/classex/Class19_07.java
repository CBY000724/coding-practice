package com.cby.day20260814.classex;
class multi{
	public static boolean mul(int a) {
		if(a % 7 == 0) {
			return true;
		} else {
			return false;
		}
	}
}

public class Class19_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		System.out.println(multi.mul(num));
		
		sc.close();

	}

}
