package com.cby.day20260806.loop.preview;

public class Loop324_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		String[] a = new String[5];
		
		System.out.println("문자열 5개를 입력하세요");
		for(int i = 0;i<a.length;i++) {
			System.out.print((i + 1)+"번째 문자열입력: ");
			a[i] = sc.nextLine();
		}
		
		System.out.print("찾을 문자열 입력: ");
		String target = sc.nextLine(); 
		
		int targetIndex = -1;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i].equals(target)) {
				targetIndex = i;
				break;
			}
			
		}
		
		if(targetIndex != -1) {
			System.out.println(String.format("%s은(는) %d번째 인덱스에 있습니다", target, targetIndex));
		} else {
			System.out.println(String.format("%s은(는) 배열에 없습니다", target));
		}
		
		sc.close();
			

	}

}
