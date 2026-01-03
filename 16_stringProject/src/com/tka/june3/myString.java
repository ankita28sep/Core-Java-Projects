package com.tka.june3;

public class myString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String m="hii";
		String m2="HII";
		String m3=new String("hii");
		System.out.println(m==m3);//false == checks memory address
		System.out.println(m==m3.intern());//true SCP address
		System.out.println(m.equals(m3));//true this method checks for value
		

	}

}
