package com.the.ex;
import java.util.Arrays;

public class ArrangementPrac {

	public static void main(String[] args) {
//		int[] numbers = {1, 2, 3, 4, 5};
//		System.out.println("1. 정수 배열: "+ Arrays.toString(numbers));
//		System.out.println(" 배열 인덱스: " + numbers[0]+numbers[2]+numbers[4]);
		
//		int[] arrayWithSize = new int[5];
//		System.out.println("2. 빈 배열{초기값 0):"+Arrays.toString(arrayWithSize));
//		
//		arrayWithSize[0] = 10;
//		arrayWithSize[4] = 20;
//		System.out.println("3. 요소 수정 후: "+ Arrays.toString(arrayWithSize));
//		
//		System.out.println(arrayWithSize[1] + arrayWithSize[4]);
//		
//		System.out.println("4. 배열 길이: " + arrayWithSize.length);
		
		int humanAge1 = 10;
		int humanAge2 = 12;
		int humanAge3 = 15;
		int humanAgeArr[] = {10,12,15};
		// int[] humanAgeArr = {10, 12, 15};와 동일
		System.out.println(humanAge1);
		
		System.out.println(humanAgeArr[0]);
		
		humanAge2 = 8;
		humanAgeArr[1] = 8; //배열의 값 변경
		humanAge3 = humanAge3 + 3; //human3 기본 나이에 3 더하기
		humanAgeArr[2] = humanAgeArr[2]+3;
		System.out.println(humanAge1+":"+humanAge2+":"+humanAge3);
		System.out.println(humanAgeArr[0]+":"+humanAgeArr[1]+":"+humanAgeArr[2]);
		System.out.println(humanAgeArr); //배열의 주소 출력
		System.out.println(Arrays.toString(humanAgeArr)); //배열내용출력
		
		
	
		
		
		
		
		
	}

}
