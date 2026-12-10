package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_16 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int num = Integer.parseInt(sc.nextLine());
		int count = 0;
		
		for(int i = 1;i<=1000;i++) {
			if(i % num == 0) {
				count++;
			}
			
		}
		
		System.out.println(count+"개");
		
		sc.close();

	}

}
