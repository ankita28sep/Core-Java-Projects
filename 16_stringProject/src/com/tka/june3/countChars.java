package com.tka.june3;

public class countChars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="a very warm good morning to everyone!";
		int count=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==' ') {
				
				count++;
			}
			
		}
		System.out.println("number of spaces in this strings are: " +count);
		System.out.println("number of words in this strings are: " + ++count);
		int cnt=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='o') {
				cnt++;
			}
		}
			
		System.out.println("number of o's in this strings are: " +count);	
	}

}
