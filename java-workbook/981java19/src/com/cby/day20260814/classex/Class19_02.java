package com.cby.day20260814.classex;
class Cup{
	public static int cupPrice(int count, int price) {
		return count * price;
	}
}


public class Class19_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("구입한 컵의 개수 입력: ");
		int count = Integer.parseInt(sc.nextLine());
		System.out.print("구입한 컵의 가격 입력: ");
		int price = Integer.parseInt(sc.nextLine());
		
		int totalPrice = Cup.cupPrice(count, price);
		System.out.println(totalPrice+"원");
		
		sc.close();
	}

}
