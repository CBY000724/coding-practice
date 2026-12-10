package com.cby.day20260806.controlex;

public class Class290_18 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("소득금액 입력 ex)5억 = 50000): ");
		int a = Integer.parseInt(sc.nextLine());
		double tax = 0;
		
		if(a <= 1200) {
			tax = a * 0.06;
		} else if(a <= 4600) {
			tax = a * 0.15 - 108;
		} else if(a <= 8800) {
			tax = a * 0.24 - 522;
		} else if(a <= 15000) {
			tax = a * 0.35 - 1490;
		} else if(a <= 30000) {
			tax = a * 0.38 - 1940;
		} else if(a <= 50000) {
			tax = a * 0.40 - 2540;
		} else {
			tax = a * 0.42 - 3540;
		}
		double realTaxRate = (tax / a) * 100;
		
		System.out.println(String.format("내야할 세금은 %.0f만원 입니다",tax));
		System.out.println(String.format("실제 적용되는 세율: %.2f%%입니다",realTaxRate));
		
		sc.close();

	}

}
