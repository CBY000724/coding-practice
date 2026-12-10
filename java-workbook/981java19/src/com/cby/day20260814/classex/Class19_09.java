package com.cby.day20260814.classex;

class Sum{
	public static int sum(int a, int b) {
		int sum = 0;
		if(a > b) {
			int temp = 0;
			temp = a;
			a = b;
			b = temp;
		}
		for(int i = a;i<=b;i++) {
			sum = sum + i;
		}
		return sum;
	}
}

public class Class19_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		System.out.println(Sum.sum(a, b));
		
		sc.close();

	}

}
