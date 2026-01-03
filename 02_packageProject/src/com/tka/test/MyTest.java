package com.tka.test;
import com.tka.controller.A;
public class MyTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//for controller package class A
		com.tka.test.A a1=new com.tka.test.A();
		System.out.println(a1.p);
		a1.m1();
		//for test package class A
		A a=new A();
		System.out.println(a.p);
		a.m1();
		
	}

}
