package com.cby.day20260814.classex;

class Function2{
	public static int a;	//모든지역에서 접근가능
	protected static int b; //다른 패키지에서도 상속받으면 사용가능
	static int c;			//같은 패키지에서만 사용가능
	private static int d;	//같은 클래스에서만 사용가능
}

public class JavaClass03 {
	public static int a;	
	protected static int b;
	static int c;			
	private static int d;

	public static void main(String[] args) {
		
		Function2.a = 10;
		Function2.b = 10;
		Function2.c = 10;
		//Function2.d = 10;
		
		JavaClass03.d = 30; //같은 클래스여서 접근가능

	}

}
