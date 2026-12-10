package com.cby.day20260806.loop.preview;

public class Loop324_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		int[] a = new int[5];
		
		System.out.println("숫자 5개를 입력하세요");
		for(int i = 0;i<a.length;i++) {
			System.out.print((i + 1)+"번째 숫자: ");
			a[i] = sc.nextInt();
		}
		
		System.out.print("찾을 숫자 입력: ");
		int target = sc.nextInt();
		
		int targetIndex = -1;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i] == target) {
				targetIndex = i;
				break;
			}
		}
		
		if(targetIndex != -1) {
			System.out.println(String.format("%d은(는) %d번 인덱스에 있습니다.",
					target, targetIndex));
		} else {
			System.out.println(String.format("%은(는) 배열안에 없습니다",target));
		}
		
		sc.close();

	}

}
