package com.the.ex;

public class ScannerHouseholdAccountBook {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("구매 물품 입력>>");
		String item1 = sc.nextLine();
		System.out.println("물품 가격 입력>>");
		int itemCost1 = Integer.parseInt(sc.nextLine());
		System.out.println("물품 개수 입력>>");
		int itemCount1 = Integer.parseInt(sc.nextLine());
		int sum1 = itemCost1 * itemCount1;
		
		System.out.println("구매 물품 입력>>");
		String item2 = sc.nextLine();
		System.out.println("물품 가격 입력>>");
		int itemCost2 = Integer.parseInt(sc.nextLine());
		System.out.println("물품 개수 입력>>");
		int itemCount2 = Integer.parseInt(sc.nextLine());
		int sum2 = itemCost2 * itemCount2;
		
		System.out.println("구매 물품 입력>>");
		String item3 = sc.nextLine();
		System.out.println("물품 가격 입력>>");
		int itemCost3 = Integer.parseInt(sc.nextLine());
		System.out.println("물품 개수 입력>>");
		int itemCount3 = Integer.parseInt(sc.nextLine());
		int sum3 = itemCost3 * itemCount3;
		int totalsum = sum1 + sum2 + sum3;
		String item01= String.format("1. %s: %d원 (%d원 x %d개)", item1, sum1, itemCost1, itemCount1);
		String item02= String.format("2. %s: %d원 (%d원 x %d개)", item2, sum2, itemCost2, itemCount2);
		String item03= String.format("3. %s: %d원 (%d원 x %d개)", item3, sum3, itemCost3, itemCount3);
		String totalsum1 = String.format("총 지출 합계: %d원", totalsum);
		
		System.out.println("=======================================");
		System.out.println("\t<< 가계부 요약 >>");
		System.out.println("=======================================");
		System.out.println(item01);
		System.out.println(item02);
		System.out.println(item03);
		System.out.println("---------------------------------------");
		System.out.println(totalsum1);
		System.out.println("=======================================");
		
		sc.close();
		

	}

}
