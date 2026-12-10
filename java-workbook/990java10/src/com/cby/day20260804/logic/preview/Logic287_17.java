package com.cby.day20260804.logic.preview;

public class Logic287_17 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("소득금액 입력(단위 생략 ex)5억원 = 50000): ");
		int tax = Integer.parseInt(sc.nextLine());
		
		double resultTax = 0;
		
		if(tax <= 1200) {
			resultTax = tax * 0.06;
		} else if(tax <= 4600) {
			resultTax = (tax * 0.15) - 108;
		} else if(tax <= 8800) {
			resultTax = (tax * 0.24) - 522;
		} else if(tax <= 15000) {
			resultTax = (tax * 0.35) - 1490;
		} else if(tax <= 30000) {
			resultTax = (tax * 0.38) - 1940;
		} else if(tax <= 50000) {
			resultTax = (tax * 0.4) - 2540;
		} else if(tax > 50000) {
			resultTax = (tax * 0.42) - 3540;
		}
		System.out.println(String.format("납부하실 세금은 %.0f만원입니다",resultTax));
		
		sc.close();
		
		
		
		
		

	}

}
