package com.cby.day20260806.loop.control.preview;

public class LoopControl309_14 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		int i = 0;
		int count = 0;
		while(i < 5) {
			System.out.print("수학점수 입력: ");
			int a = Integer.parseInt(sc.nextLine());
			i++;
			if(a <= 60) {
				count = count + 1;
			}

		}
		System.out.println(String.format("60점 이하 점수는 %d개 입니다",count));
		
		sc.close();


	}

}
