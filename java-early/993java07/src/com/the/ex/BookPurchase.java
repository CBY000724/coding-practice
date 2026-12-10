package com.the.ex;

public class BookPurchase {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
	
		PurchaseItem book1 = new PurchaseItem();
		PurchaseItem book2 = new PurchaseItem();
		PurchaseItem book3 = new PurchaseItem();
		
		System.out.println("===========================================");
		System.out.println("\t도서 구매 내역 입력 프로그램");
		System.out.println("===========================================");
		
		//첫번째 책 구매 내역
		System.out.println("[1/3] 첫 번째 구매 내역을 입력합니다.");
		System.out.print("책 이름: ");
		book1.name = sc.nextLine();
		System.out.print("단가 (원): ");
		book1.price = Integer.parseInt(sc.nextLine());
		System.out.print("수량: ");
		book1.quantity = Integer.parseInt(sc.nextLine());
		book1.cost = book1.price * book1.quantity;
		
		PurchaseItem.totalCost = PurchaseItem.totalCost + (book1.price * book1.quantity);
		
		//두번째 책 구매 내역
		System.out.println("[2/3] 두 번째 구매 내역을 입력합니다.");
		System.out.print("책 이름: ");
		book2.name = sc.nextLine();
		System.out.print("단가 (원): ");
		book2.price = Integer.parseInt(sc.nextLine());
		System.out.print("수량: ");
		book2.quantity = Integer.parseInt(sc.nextLine());
		book2.cost = book2.price * book2.quantity;
		
		PurchaseItem.totalCost = PurchaseItem.totalCost + (book2.price * book2.quantity);
		
		//세번째 책 구매 내역
		System.out.println("[3/3] 세 번째 구매 내역을 입력합니다.");
		System.out.print("책 이름: ");
		book3.name = sc.nextLine();
		System.out.print("단가 (원): ");
		book3.price = Integer.parseInt(sc.nextLine());
		System.out.print("수량: ");
		book3.quantity = Integer.parseInt(sc.nextLine());
		book3.cost = book3.price * book3.quantity;
		
		//책 구매 내역 총합
		PurchaseItem.totalCost = PurchaseItem.totalCost + (book3.price * book3.quantity);
		
		
		System.out.println("=======================================");
		System.out.println("\t<< 도서 구매 내역 >>");
		System.out.println("=======================================");
		System.out.println(String.format("1. %s: %d원 (%d원 x %d권)", 
				book1.name, book1.cost, book1.price, book1.quantity));
		System.out.println(String.format("2. %s: %d원 (%d원 x %d권)", 
				book2.name, book2.cost, book2.price, book2.quantity));
		System.out.println(String.format("3. %s: %d원 (%d원 x %d권)", 
				book3.name, book3.cost, book3.price, book3.quantity));
		System.out.println("---------------------------------------");
		System.out.println(String.format("총 구매 금액: %d원",PurchaseItem.totalCost));
		System.out.println("=======================================");
		
		
		sc.close();

	}

}
