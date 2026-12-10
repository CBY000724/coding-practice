package com.the.ex;

public class Tree {
	public String name = "나무이름";
	public int price = 500;

	public static void main(String[] args) {
		
		Tree[] arrTree = new Tree[3]; //Tree라는 객체를 담을 자리 3칸을 만들고 그 배열이 arrtree이다
		arrTree[0] = new Tree();
		arrTree[0].name = "감나무";
		arrTree[0].price = 100;
		
		Tree t1 = new Tree();
		arrTree[1] = t1; //arrTree[1] = new Tree(); 가능
		arrTree[1].name = "배나무";
		arrTree[1].price = 200;
		
		arrTree[2] = arrTree[0];
		
		System.out.println(arrTree[0].name);
		System.out.println(arrTree[1].name);
		System.out.println(arrTree[2].name);
	}

}
