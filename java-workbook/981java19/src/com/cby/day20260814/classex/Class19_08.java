package com.cby.day20260814.classex;

class Repeat{
	public static void fuc(String str, int a) {
		for(int i = 0; i<a;i++) {
			System.out.print(str+" ");
		}
	}
}

public class Class19_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("문자열 입력: ");
		String str = sc.nextLine();
		System.out.print("반복횟수 입력: ");
		int count = Integer.parseInt(sc.nextLine());
		
		Repeat.fuc(str,count);
		
		sc.close();

	}

}
