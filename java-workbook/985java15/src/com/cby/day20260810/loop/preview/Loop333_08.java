package com.cby.day20260810.loop.preview;

public class Loop333_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		String[] a = new String[5];
		
		for(int i = 0;i<a.length;i++) {
			System.out.print(i+"번째 문자열 입력: ");
			String str = sc.nextLine();
			a[i] = str;
		}
		
		System.out.print("찾을 문자열 입력: ");
		String find = sc.nextLine();
		
		boolean found = false;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i].equals(find)) {
				System.out.println(String.format("%s는 %d번째 인덱스에 있습니다",find,i));
				found = true;
				break;
			}
		}
		if(!found) {
			System.out.println("찾으시는 문자열은 인덱스에 없습니다");
		}
		
		sc.close();

	}

}
