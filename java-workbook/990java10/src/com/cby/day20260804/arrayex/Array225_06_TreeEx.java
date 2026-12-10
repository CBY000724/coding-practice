package com.cby.day20260804.arrayex;
class Tree{
	public String name = "나무이름";
	public int price = 500;
}
public class Array225_06_TreeEx {

	public static void main(String[] args) {
		Tree[] arrTree = new Tree[3];
		arrTree[0] = new Tree();
		arrTree[0].name = "감나무";
		arrTree[0].price = 100;
		
		arrTree[1] = new Tree();
		arrTree[1].name = "배나무";
		arrTree[1].price = 200;
		
		arrTree[2] = arrTree[0];
		
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d",
				arrTree[0].name, arrTree[0].price));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d",
				arrTree[1].name, arrTree[1].price));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d",
				arrTree[2].name, arrTree[2].price));

	}

}
