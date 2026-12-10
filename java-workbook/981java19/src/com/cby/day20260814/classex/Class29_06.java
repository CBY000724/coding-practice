package com.cby.day20260814.classex;
class Multiplication{
	public static void dan(int a) {
		for(int i = 1;i<10;i++) {
			System.out.println(String.format("%d X %d = %d",a,i,a*i));
		}
	}
}

public class Class29_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("구구단 단 입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		Multiplication.dan(num);
		
		sc.close();

	}

}
