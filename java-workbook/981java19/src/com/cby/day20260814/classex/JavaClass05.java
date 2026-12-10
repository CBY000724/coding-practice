package com.cby.day20260814.classex;
class Function{
	public static void function(int a) {
		for(int i = 0;i<a;i++) {
			System.out.println("안녕하세요");
		}
		return;
	}
}

public class JavaClass05 {

	public static void main(String[] args) {
		//횟수를 입력받아 횟수만큼 인사하는 메소드를 구현해보자.
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.print("인사할 횟수 입력: ");
		int count = Integer.parseInt(sc.nextLine());
		Function.function(count);
		
		sc.close();

	}

}
