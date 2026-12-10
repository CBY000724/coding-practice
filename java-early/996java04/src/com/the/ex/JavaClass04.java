package com.the.ex;

public class JavaClass04 {

	public static void main(String[] args) {
		/*
		 변수 사용법
		 선언
		 자료형 변수명;
		 변수명 = 변수값;
		 
		 자료형 변수명 = 변수값;
		 */
		int a=10;
		int b;
		b=10;
		// 변수에 원하는 값을 할당하는 방법은 = 연산자를 사용한다.
		b=40;
		System.out.println(b);//40이 나온다.
		b=15;
		System.out.println(b);//15가 나온다.
		// 변수로 다른 값을 할당할 수 있다
		a=b;
		System.out.println(a);//15
		// 변수로 연산한 결과를 할당할 수 있다.
		a=b+1;
		System.out.println(a);//16
		// 자기 자신에게 변경된 값을 할당할 수 있다.
		b=b+10;
		System.out.println(b);//25
		b=a+b;
		System.out.println(b);
		// 변수는 식별자여서 같은이름으로 2개이상 선언할 수 없다.
		//int a=20;
		//a=5 a에 5가 들어감
		//a==5 a랑 5가 같음
			
	}

}
