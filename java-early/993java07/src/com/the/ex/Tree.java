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
		mango.name = "Mango";
		mango.price = 200;
		mango.time = 4;
		mango.xp = 4;
		mango.treeCount = 7;
		mango.maxTreeCount = 50;
		
		Tree papaya = new Tree();
		papaya.name = "Papaya";
		papaya.price = 375;
		papaya.time = 6;
		papaya.xp = 6;
		papaya.treeCount = 6;
		papaya.maxTreeCount = 50;
		
		Tree bananaPalm = new Tree();
		bananaPalm.name = "Banana Palm";
		bananaPalm.price = 500;
		bananaPalm.time = 5;
		bananaPalm.xp = 5;
		bananaPalm.treeCount = 7;
		bananaPalm.maxTreeCount = 50;
		
		Tree lemon = new Tree();
		lemon.name = "Lemon";
		lemon.price = 750;
		lemon.time = 8;
		lemon.xp = 8;
		lemon.treeCount = 1;
		lemon.maxTreeCount = 50;
		
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d", mango.name, mango.price, 
				mango.time, mango.xp, mango.treeCount, mango.maxTreeCount));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d", papaya.name, papaya.price, 
				papaya.time, papaya.xp, papaya.treeCount, papaya.maxTreeCount));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d", bananaPalm.name, bananaPalm.price, 
				bananaPalm.time, bananaPalm.xp, bananaPalm.treeCount, bananaPalm.maxTreeCount));
		System.out.println(String.format("나무 이름: %s, 나무 가격: %d, 키우는데 걸리는 시간: %dh,"
				+ " 경험치: %d, 현재 심은 나무수: %d, 최대 심을 수 있는 나무수: %d", lemon.name, lemon.price, 
				lemon.time, lemon.xp, lemon.treeCount, lemon.maxTreeCount));
		
		

	}

}
