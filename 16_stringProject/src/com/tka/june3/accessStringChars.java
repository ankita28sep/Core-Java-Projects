package com.tka.june3;

public class accessStringChars {

	public static void main(String[] args) {
       String s="INSTAGRAM";
       System.out.println(s);
       System.out.println(s.charAt(3));
       System.out.println(s.charAt(5));
       for(int i=0;i<s.length();i++) {
    	   System.out.println(i+"="+s.charAt(i));
       }
	}

}
