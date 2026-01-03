package com.tka.june4;

public class ReverseString {
//STRINGBUILDER.REVERSE()
	public static void myReverse(String str) {
		StringBuilder sb=new StringBuilder(str);
		String reverse=sb.reverse().toString();
	System.out.println(reverse);
}
//FOR LOOP
	public static void mr(String s) {
		String reversed="";
		for(int i=s.length()-1;i>=0;i--) {
			reversed+=s.charAt(i);
		}
		System.out.println( reversed);
		
	}
	//using tocharArray()
	public static void reverse(String str) {
		char[]chars=str.toCharArray();
		String reversed="";
		for(int i=str.length()-1;i>=0;i--) {
			reversed+=chars[i];
		}
		System.out.println(reversed);
		
}
	//StringBuilder append method
	public static void sb(String s) {
		StringBuilder reversed=new StringBuilder();
		for(int i=s.length()-1;i>=0;i--) {
			reversed.append(s.charAt(i));
		}
		System.out.println(reversed.toString());
	}
	}
