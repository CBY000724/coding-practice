package com.cby.day20260819.ArrayListex;
import java.util.ArrayList;
public class JavaClass09 {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		
		//데이터 추가
		list.add("Milk");
		list.add("Bread");
		list.add("Eggs");
		
		System.out.println("초기 list: "+list);
		
		//특정 인덱스에 요소 추가
		list.add(1,"Cheese");
		System.out.println("요소추가 list: "+list);
		
		//요소접근 get 및 size
		String item = list.get(1);
		System.out.println("1번 인덱스 값: "+item);
		
		//요소 제거
		list.remove("Bread");
		System.out.println("Bread 삭제 list: "+list);
		list.remove(2);
		System.out.println("2번 인덱스 삭제 list: "+list);
		
		list.set(0,"Banana");
		
		//list 내용 출력
		for(int i = 0;i<list.size();i++) {
			System.out.println(list.get(i));
		}
		
		for(String element : list) {
			System.out.println(element);
		}
		
		
		

	}

}
