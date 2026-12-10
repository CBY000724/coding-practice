package com.the.ex;
//import java.util.Scanner; 사용시 Scanner만 써도 작동함
public class JavaClass04 {
	public static final int SNACK_COST = 2600;

	public static void main(String[] args) {
		//과자 가격이 2600원일때 사용자가 돈을 지불하면
		//과자 몇봉지와 거스름돈 얼마를 받아야 하는지 출력하는 프로그램
		
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.println(String.format(
				"사용자에게 과자 하나는 %d원입니다. 얼마를 입금할 계획이신가요?",SNACK_COST));
		int money = Integer.parseInt(sc.nextLine());
		System.out.println("총 입금액: "+money+"원");
		
		int snackCount = money / SNACK_COST;
		int change = money % SNACK_COST;
		String str1 = String.format("받을 과자는 %d봉지이고 거스름돈은 %d원 입니다.", snackCount, change);
		//System.out.println("받을 과자는 "+snackCount+"봉지이고 거스름돈은 "+change+"원 입니다.");
		System.out.println(str1);
		
		sc.close();
		

	}

}
