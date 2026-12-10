package com.the.ex;

public class Tree {
	public String name;
	public int price;
	public int time;
	public int xp;
	public int treeCount;
	public int maxTreeCount;

	public static void main(String[] args) {
		Tree mango = new Tree();
		Owner mango1 = new Owner();
		mango.name = "Mango";
		mango.price = 200;
		mango.time = 4;
		mango.xp = 4;
		mango.treeCount = 7;
		mango.maxTreeCount = 50;
		mango1.name = "김철수";
		mango1.age = 25;
		mango1.contact = 35433244;
		
		
		Tree papaya = new Tree();
		Owner papaya1 = new Owner();
		papaya.name = "Papaya";
		papaya.price = 375;
		papaya.time = 6;
		papaya.xp = 6;
		papaya.treeCount = 6;
		papaya.maxTreeCount = 50;
		papaya1.name = "홍길동";
		papaya1.age = 40;
		papaya1.contact = 94454353;
		
		Tree bananaPalm = new Tree();
		Owner bananaPalm1 = new Owner();
		bananaPalm.name = "Banana Palm";
		bananaPalm.price = 500;
		bananaPalm.time = 5;
		bananaPalm.xp = 5;
		bananaPalm.treeCount = 7;
		bananaPalm.maxTreeCount = 50;
		bananaPalm1.name = "홍길남";
		bananaPalm1.age = 56;
		bananaPalm1.contact = 54534232;
		
		Tree lemon = new Tree();
		Owner lemon1 = new Owner();
		lemon.name = "Lemon";
		lemon.price = 750;
		lemon.time = 8;
		lemon.xp = 8;
		lemon.treeCount = 1;
		lemon.maxTreeCount = 50;
		lemon1.name = "신짱구";
		lemon1.age = 5;
		lemon1.contact = 45345345;
		
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d, 나무 주인: %s,"
				+ " 나무 주인의 나이:%d , 나무 주인의 연락처:%d ", mango.name, mango.price, 
				mango.time, mango.xp, mango.treeCount, mango.maxTreeCount,
				mango1.name, mango1.age, mango1.contact));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d, 나무 주인: %s,"
						+ " 나무 주인의 나이: %d, 나무 주인의 연락처: %d", papaya.name, papaya.price, 
				papaya.time, papaya.xp, papaya.treeCount, papaya.maxTreeCount,
				papaya1.name, papaya1.age, papaya1.contact));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d, 나무 주인: %s,"
				+ " 나무 주인의 나이: %d, 나무 주인의 연락처: %d", bananaPalm.name, bananaPalm.price, 
				bananaPalm.time, bananaPalm.xp, bananaPalm.treeCount, bananaPalm.maxTreeCount,
				bananaPalm1.name, bananaPalm1.age, bananaPalm1.contact));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d, 나무 주인: %s,"
				+ " 나무 주인의 나이: %d, 나무 주인의 연락처: %d", lemon.name, lemon.price, 
				lemon.time, lemon.xp, lemon.treeCount, lemon.maxTreeCount,
				lemon1.name, lemon1.age, lemon1.contact));
		
		

	}

}
