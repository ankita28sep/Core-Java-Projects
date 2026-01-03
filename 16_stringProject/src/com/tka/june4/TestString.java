package com.tka.june4;

public class TestString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello";
		System.out.println(s.hashCode());
		String s1="HELLO";
		String s2="hello";
		System.out.println(s2.hashCode());
		System.out.println(s==s1);
		System.out.println(s2.equals(s));
		s2=s1;
		System.out.println(s2);
		System.out.println(s2.hashCode());
		
		System.out.println(s2==s1);
		System.out.println(s2.equals(s1));
		
	}

}
