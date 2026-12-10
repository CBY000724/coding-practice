package com.cby.day20260807.controller.preview;

public class Multiple_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int correct = 0;
		
		int a[] = new int[3];
		for(int i = 0; i < a.length;i++) {
			System.out.print(i+"번째 숫자 입력: ");
			int num = Integer.parseInt(sc.nextLine());
			a[i] = num;
			if(num !=0 && num % 3 == 0) {
				correct = correct + 1;
			}
		
		}
		System.out.println(String.format("%d%d%d %d개",a[0],a[1],a[2],correct));
		
		sc.close();

	}

}
