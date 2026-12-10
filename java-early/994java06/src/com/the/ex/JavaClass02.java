package com.the.ex;

public class JavaClass02 {

	public static void main(String[] args) {
		
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.println("정수입력 >>");
		int a = Integer.parseInt(sc.nextLine());
		// int a = sc.nextInt(); 로 줄일수있지만 엔터찌꺼기가 남으므로 nextLine을 사용하는게 낫다
		String str1 = sc.nextLine(); // 사용자에게 엔터를 입력받아서 다음줄로 넘기는 역할
		str1 = sc.nextLine();
		System.out.println("입력값:"+a);
		System.out.println("입력값:"+str1);
		
		sc.close();
		
	}

}
