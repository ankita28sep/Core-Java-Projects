package com.tka.june4;

public class StringLogic {
	//USING LENGTH()
	public static void myLength(String str) {
		int length=0;
		length=str.length();
		System.out.println("string length is:"+length);
}//USING FOR LOOP
	public static void strLength(String s) {
		int len=0;
		for(int i=0;i<s.length();i++) {
			len++;
		}
		System.out.println("string length is:"+len);
	}//USING TOCHARARRAY
	public static void strLen(String str) {
	int cnt=0;
	char[]arr=str.toCharArray();
	for(int i=0;i<arr.length;i++) {
		cnt++;
}	
	System.out.println("string length is:"+cnt);
	}
	//SIMPLEST way without using length()
	public static void lengthOfString(String str) {
		int length=str.toCharArray().length;
		System.out.println(length);
	}
	}