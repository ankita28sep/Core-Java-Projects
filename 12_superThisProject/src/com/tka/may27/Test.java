package com.tka.may27;

public class Test {

	public static void main(String[] args) {
		Calculator c1=new Calculator();
		System.out.println("c1 address "+c1);
		System.out.println(c1.m1(20, 30));
		System.out.println(c1.m2(40, 50));
	
	Calculator c2=new Calculator();
	System.out.println("c2 address "+c2);
	System.out.println(c2.m1(67, 87));
	System.out.println(c2.m2(32, 19));
	System.out.println(c1.m2(40, 50));
}
}

