package com.tka.may12;

public class Student {
	int roll;
	String name;
	int marks;
	
	//default constructor,zero para
	Student(){
		System.out.println("Zero parameterized constructor");
	}
	Student(int r,String m){
		roll=r;
		name=m;
	}
	
	Student(int r,String n,int m){
		roll=r;
		name=n;
		marks=m;
	}
	void display() {
		System.out.println(roll);
		System.out.println(name);
		System.out.println(marks);
	}
}
