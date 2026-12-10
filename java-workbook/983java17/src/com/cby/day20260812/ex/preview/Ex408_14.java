package com.cby.day20260812.ex.preview;

public class Ex408_14 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("시작 요일 입력(0~6): ");
		int startDay = Integer.parseInt(sc.nextLine());
		System.out.print("일수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		System.out.println("일\t월\t화\t수\t목\t금\t토");
		
		for(int i = 0;i<startDay;i++) {
				System.out.print("\t");
		}
		
		for(int day = 1; day<=a;day++) {
			System.out.print(day + "\t");
			
			if((startDay + day) % 7 == 0) {
				System.out.println();
			}
		} 
		
		sc.close();
		

	}

}
