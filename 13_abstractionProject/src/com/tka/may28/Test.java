package com.tka.may28;

public abstract class Test {

	public static void main(String[] args) {
	Child c1=new Child();
	System.out.println(c1.a);
	System.out.println(c1.n);
	c1.m1(10);
	c1.m2();
	c1.m3("byee");
	MyInterface m1=new Child();
	m1.m1(40);
	m1.m2();
	m1.m3("hieee");
	System.out.println(m1.a);
	}

}
