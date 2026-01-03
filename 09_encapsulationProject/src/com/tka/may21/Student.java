package com.tka.may21;

public class Student {
	private int pin=347668;
	private int roll;
	private String name;
	private int marks;
	Student(){
		
	}
	Student(int r,String n,int m){
		roll=r;
		name=n;
		marks=m;
	}
public void changeMarks(int mar) {
	marks=mar;
}
public int  getMarks(int pass) {
	if(pin!=pass) {
	System.out.println("Wrong Password");
	}
	return marks;
}
}


