package com.tka.may15;

public class Student {
	int roll;
	String name;
	static String cname;
	Student(int r,String n){
		roll=r;
		name=n;
		cname="billgates college";
	}
	void display() {
		System.out.println("roll= "+roll);
		System.out.println("name= "+name);
		System.out.println("college name= "+cname);
		
	}
}
