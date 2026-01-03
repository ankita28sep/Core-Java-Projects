package com.tka.may27;

public class Calculator {
	int m1(int n1,int n2) {
		return n1+n2;
	}
	
		
	int m2(int n1,int n2) {
		System.out.println("m2 this "+this);
	 int sum=this.m1(n1, n2);
		return sum/2;
	}
	
}
