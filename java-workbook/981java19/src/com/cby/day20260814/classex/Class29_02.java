package com.cby.day20260814.classex;

class Name{
	String name ="";
	String email = "";
	int number = 0;
	
	public void name(String name,String email,int number) {
		this.name = name;
		this.email = email;
		this.number = number;
	}
}


public class Class29_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("이름 입력: ");
		String name = sc.nextLine();
		System.out.print("이메일 입력: ");
		String email = sc.nextLine();
		System.out.print("번호 입력:");
		int number = Integer.parseInt(sc.nextLine());
		
		Name a = new Name();
		a.name(name,email,number);
		
		System.out.println("이름: "+a.name);
		System.out.println("이메일: "+a.email);
		System.out.println("번호: "+a.number);
		
		
		sc.close();
	}

}
