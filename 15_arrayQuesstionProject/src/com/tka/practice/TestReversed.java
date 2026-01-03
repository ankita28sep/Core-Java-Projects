package com.tka.practice;

public class TestReversed {

	public static void main(String[] args) {
		int arr[]= {34,57,78,54,98,23,45};
		int[] reversed=ReverseArray.reverse(arr);
		for(int i=0; i<arr.length;i++) {
			System.out.println(reversed[i]);
		}
	}

}
