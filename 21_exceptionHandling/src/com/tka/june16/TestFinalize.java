package com.tka.june16;

public class TestFinalize {

	public static void main(String[] args) {
	Student s=new Student(10);
	Student s2=s;
	System.out.println(s.roll);
	s=null;
	System.gc();
	s2=null;
	System.gc();
	}

}
