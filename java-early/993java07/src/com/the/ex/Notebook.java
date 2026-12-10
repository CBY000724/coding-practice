package com.the.ex;

public class Notebook {
	public String maker;
	public String cpu;
	public double screenSize;
	public int memory;
	public int storage;
	public String os;
	public double weight;
	

	public static void main(String[] args) {
		Notebook notebook1 = new Notebook();
		notebook1.maker = "ASUS";
		notebook1.cpu = "인텔";
		notebook1.screenSize = 15.6;
		notebook1.memory = 16;
		notebook1.storage = 256;
		notebook1.os = "미포함";
		notebook1.weight = 1.65;
		
		Notebook notebook2 = new Notebook();
		notebook2.maker = "APPLE";
		notebook2.cpu = "애플(ARM)";
		notebook2.screenSize = 13.3;
		notebook2.memory = 8;
		notebook2.storage = 256;
		notebook2.os = "macOS Big Sur";
		notebook2.weight = 1.29;
		
		System.out.println(String.format("제조사: %s, CPU 종류: %s, 화면 크기: %.1f인치,"
				+ " 메모리: %dGB, 저장 용량: %dGB, 운영체제: %s, 무게: %.2fkg", notebook1.maker,
				notebook1.cpu, notebook1.screenSize, notebook1.memory, notebook1.storage,
				notebook1.os, notebook1.weight));
		System.out.println(String.format("제조사: %s, CPU 종류: %s, 화면 크기: %.1f인치,"
				+ " 메모리: %dGB, 저장 용량: %dGB, 운영체제: %s, 무게: %.2fkg", notebook2.maker,
				notebook2.cpu, notebook2.screenSize, notebook2.memory, notebook2.storage,
				notebook2.os, notebook2.weight));
		
		
		
		
	}

}
