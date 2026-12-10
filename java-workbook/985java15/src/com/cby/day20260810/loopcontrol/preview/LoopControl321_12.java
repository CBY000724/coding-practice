package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_12 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		int i = 1;
		while(true) {
			if(i % a  ==  0 && i % b == 0) {
				System.out.println(String.format("최소공배수: %d",i));
				break;
			}
			i++;
		}
		
		sc.close();

	}

}
