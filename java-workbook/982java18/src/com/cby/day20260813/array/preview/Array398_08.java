package com.cby.day20260813.array.preview;

public class Array398_08 {

	public static void main(String[] args) {
		  int [] arr= {7,5,9,0,3,1,6,2,4,8};
			for(int j=0;j<arr.length-1;j++) {
				for(int i=0;i<arr.length-1;i++) {
					if(arr[i] <arr[i+1]) {
						int temp=arr[i];
						arr[i]=arr[i+1];
						arr[i+1]=temp;
					}
				}
			}
			for (int i = 0; i < arr.length; i++) {
			    System.out.print(arr[i] + " ");
			}

	}

}
