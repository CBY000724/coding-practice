package com.cby.day20260804.arrayex;
import java.util.Arrays;

public class ArrayEx218_01 {

	public static void main(String[] args) {
		int humanAge1=10;
		int humanAge2=12;
		int humanAge3=15;
		int humanAgeArr[]= {10,12,15};
		
		System.out.println(humanAge1);
		System.out.println(humanAgeArr[0]);	
		
		humanAge2=8;
		humanAgeArr[1]=8;
		humanAge3=humanAge3+3;
		humanAgeArr[2]=humanAgeArr[2]+3;		
		
		System.out.println(humanAge1+":"+humanAge2+":"+humanAge3);	
		System.out.println(humanAgeArr[0]+":"+humanAgeArr[1]+":"+humanAgeArr[2]);
		System.out.println(humanAgeArr);
		System.out.println(Arrays.toString(humanAgeArr));


	}

}
