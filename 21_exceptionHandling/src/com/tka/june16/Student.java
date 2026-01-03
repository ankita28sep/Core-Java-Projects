package com.tka.june16;

public class Student {
	int roll;
	Student(int r){
		this.roll=r;
	}
	public void finalize() {
		System.out.println("before deleting object finalizze will run");
	}
}
