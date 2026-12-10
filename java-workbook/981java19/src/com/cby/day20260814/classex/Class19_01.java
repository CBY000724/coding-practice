package com.cby.day20260814.classex;
class Exchange {
	public static double change (double dollar, double rate) {
		return dollar * rate;
	}
}

public class Class19_01 {

	public static void main(String[] args) {
		double won = Exchange.change(6,1161);
		System.out.println(won);
	}

}
