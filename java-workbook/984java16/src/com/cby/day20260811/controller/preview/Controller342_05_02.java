package com.cby.day20260811.controller.preview;

public class Controller342_05_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("3자리수 입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		int hundred = num / 100;
		int ten = (num / 10) % 10;
		int one = num % 10;
		
		int count = 0;
		
		if(hundred != 0 && hundred % 3 == 0) {
			count++;
		}
		if(ten != 0 && ten % 3 == 0) {
			count++;
		}
		if(one != 0 && one % 3 == 0) {
			count++;
		}
		
		System.out.println(String.format("%d %d개",num,count));
		
		sc.close();

	}

}
