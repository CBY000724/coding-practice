package com.cby.day20260810.loopcontrolex;

public class LoopControl325_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int sum = 0;
		
		while(true) {
			System.out.print("숫자 입력: ");
			int num = Integer.parseInt(sc.nextLine());
			sum = sum + num;
			if(sum > 100) {
				System.out.print(sum);
				break;
			}
		}
		
		sc.close();

	}

}
