package com.tka.practice;

public class TestMaxMin {

	public static void main(String[] args) {
		int arr[]= {78,45,98,23,46,9,88,98,67,77,100};
		int max=FindMaxMin.findMax(arr);
		System.out.println("maximum = "+max);
		int min=FindMaxMin.findMin(arr);
		System.out.println("minimum = "+min);
	}

}
