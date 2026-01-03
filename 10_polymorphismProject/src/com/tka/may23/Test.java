package com.tka.may23;

public class Test {

	public static void main(String[] args) {
		Child c=new Child();
		System.out.println("By using child class object");
		System.out.println(c.p);
		c.marraige();
		c.money();
		c.property();
		c.money(1000);
		c.family();
		System.out.println(c.money());
		System.out.println("By using Dynamic dispatch");
		Parent obj=new Child();
		System.out.println(obj.p);
		obj.marraige();
		obj.family();
		obj.money();
	
	}

}
