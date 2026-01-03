package com.tka.array;

public class Array {
	public static void main(String []args) {
	int[]marks=new int [5];
	marks[0]=73;
	marks[1]=83;
	marks[2]=95;
	marks[3]=88;
	marks[4]=80;
	System.out.println(marks[4]);
	System.out.println(marks.length);
	System.out.println(marks[marks.length-3]);
	String name[]= {"ankita","anjali"};
	System.out.println(name.length);
	int []topper = new int[marks.length];
	for(int i=0;i<marks.length;i++) {
		if(marks[i]>80) {
			topper[i]=marks[i];
		}
		System.out.println(topper[i]);
	}
	//how to iterate array
	for(int i=0;i<marks.length;i++) {
		System.out.println(i +" = "+marks[i]);
	}
	//condition on array
	for(int i=0;i<marks.length;i++) {
		if( marks[i]%2==0) {
			System.out.println(i +" = "+marks[i]);
		}
	}
	for(int i=0;i<marks.length;i++) {
		if( marks[i]%2!=0) {
			System.out.println(i +" = "+marks[i]);
		}
	}
}}