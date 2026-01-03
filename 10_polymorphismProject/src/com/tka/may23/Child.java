package com.tka.may23;

public class Child extends Parent{
	int p=100;
	static void family() {
		System.out.println("SomeOne's family");
	}
	//static methods cannot be overriden
	//private method cannot be overriden ,property is not overriden method
	 void property( ) {
		System.out.println("bike");
	}
	 
	@Override
	public void marraige() {
		System.out.println("Girl b");
	}
	//different method signature
	 void money(int amt) {
		System.out.println("child money");
		System.out.println(amt);
}
}
