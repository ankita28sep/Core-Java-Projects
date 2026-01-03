package com.tka.may8;

public class ForLoop {

	public static void main(String[] args) {
		System.out.println("numbers from 1 to 5");
	for(int var=1;var<=5;var=var+1) {
		System.out.println(var);
	}
	System.out.println(" Even numbers from 20 to 41");
	for(int i=20;i<=41;i++) {
		if(i%2==0) {
			System.out.println(i);	
		}
	}
	System.out.println("Odd numbers from 20 to 41");
	for(int i=21;i<=41;i+=2) {
		System.out.println(i);	
	}
	//1st approach
	System.out.println("numbers from 100 to 1");
	for(int i=100;i>=1;i--) {
		System.out.println(i);	
	}
	//second approach
	System.out.println("numbers from 100 to 0");
	for(int i=0;i<=100;i++) {
		System.out.println(100-i);	
	}
	//3rd approach
		System.out.println("numbers from 100 to 0");
		for(int i=200;i<=300;i++) {
			System.out.println(300-i);	
		}
	}

}
