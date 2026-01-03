package com.tka.june4;

public class ReverseOnPosition {
	public static void main(String args[]) {
	String a="My name is Ankita";
	StringBuffer rev=new StringBuffer("");
	String[] words=a.split(" ");
	String reversed="";
	for(int i=0;i<words.length;i++) {
		System.out.println(words[i]);
		for(int j=words[i].length()-1;j>=0;j--) {
		rev.append(words[i].charAt(j));
		}
		rev.append(" ");
	
	}
	System.out.println("original String:"+a);
	System.out.println("reversed String: " +rev.toString().trim());
}
}