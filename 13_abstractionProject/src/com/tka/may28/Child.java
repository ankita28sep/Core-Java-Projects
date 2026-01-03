package com.tka.may28;

public class Child implements MyInterface{

	@Override
	public void m1(int a) {
	System.out.println("Square="+a*a);
	}

	@Override
	public void m2() {
	System.out.println("interface method");
		
	}

	@Override
	public void m3(String a) {
	System.out.println(a);
	}

}
