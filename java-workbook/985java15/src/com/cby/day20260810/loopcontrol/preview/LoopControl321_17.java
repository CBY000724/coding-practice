package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_17 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("열의 데이터 개수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		for(int i = 1;i<=100;i++) {
			System.out.print(i + "\t");
			if(i % a == 0) {
				System.out.println("");
			}
		}
		
		sc.close();
		

	}

}
