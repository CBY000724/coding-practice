package com.cby.day20260812.ex.preview;

public class Ex408_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		if(a > b) {
			int max = a;
			a = b;
			b = max;
		}
		
		for(int i = a + 1;i<b;i++) {
			if(i % 2 == 0) {
				System.out.print(i+" ");
			}
		}
		
		sc.close();

	}

}
