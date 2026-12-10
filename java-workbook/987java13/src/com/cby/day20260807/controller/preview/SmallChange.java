package com.cby.day20260807.controller.preview;

public class SmallChange {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("금액 입력(10원 이하 입력 X): ");
		int moneyInput = Integer.parseInt(sc.nextLine());
		int change1000 = moneyInput / 1000;
		int change500 = (moneyInput % 1000) / 500;
		int change100 = ((moneyInput % 1000) % 500) / 100;
		int change50 = (((moneyInput % 1000) % 500) % 100) / 50;
		int change10 = ((((moneyInput % 1000) % 500) % 100) % 50) / 10;
		
		System.out.println(String.format("천원짜리 %d개, 오백원짜리 %d개, 백원짜리 %d개, 오십원짜리 %d개, 십원짜리 %d개",
				change1000, change500, change100, change50, change10));
		
		sc.close();

	}

}
