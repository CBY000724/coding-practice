package com.cby.day20260812.ex.preview;

public class Ex408_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		for(int i = 1;i<=num;i++) {
			System.out.print(i+" ");
		}

		sc.close();

	}

}
