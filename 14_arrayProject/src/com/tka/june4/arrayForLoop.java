package com.tka.june4;

public class arrayForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]marks= {89,99,34,76,83,68};
		for(int i=0;i<marks.length;i++){
			System.out.println(i+"="+marks[i]);
		}
		System.out.println(" odd marks");
		for(int i=0;i<marks.length;i++) {
			if(marks[i]%2!=0) {
				System.out.println(marks[i]);
			}
			}
		System.out.println(" even marks");
			for(int i=0;i<marks.length;i++) {
				if(marks[i]%2==0) {
					System.out.println(marks[i]);
				}
		}
			System.out.println("marks greater than 80");
			for(int i=0;i<marks.length;i++) {
				if(marks[i]>80) {
					System.out.println(marks[i]);
				}
	}

}}

