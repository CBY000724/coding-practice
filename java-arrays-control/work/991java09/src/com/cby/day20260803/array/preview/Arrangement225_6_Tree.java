package com.cby.day20260803.array.preview;
class Tree {
	public String name = "나무이름";
	public int price = 500;
}
public class Arrangement225_6_Tree {

	public static void main(String[] args) {
		
		Tree arrTree[] = new Tree[3];
		arrTree[0] = new Tree(); // Tree 객체를 만들어 arrTree[0]에 직접 넣음
		arrTree[0].name = "감나무";
		arrTree[0].price = 100;
		
		Tree t1 = new Tree(); // Tree 객체를 하나 만들어서 t1이라는 변수에 넣어둠
		arrTree[1] = t1; // Tree 객체는 t1으로도 접근할수있고 arrTree[1]로도 접근할수있음
		//arrTree[1] = new Tree(); 
		//Tree 객체를 만들어서 중간변수 t1을 거치지 않고 arrTree[1]에 직접넣는 코드
		arrTree[1].name = "배나무";
		arrTree[1].price = 200;
		
		arrTree[2] = arrTree[0];
		
		System.out.println(arrTree[0].name);
		System.out.println(arrTree[1].name);
		System.out.println(arrTree[2].name);	


	}

}
