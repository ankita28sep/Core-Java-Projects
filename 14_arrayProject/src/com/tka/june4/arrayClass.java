package com.tka.june4;

public class arrayClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//array declaration
		int arr[]= {1,2,3,4,5};
		int arr1 []=new int [5];
		//inserting values
		arr1[0]=arr[0]+arr[4];
		arr1[2]=arr[0]*arr[4];
		arr1[3]=arr[4]-arr[0];
		arr1[4]=arr[1]*arr[3];
		arr1[1]=arr[3]%arr[1];
		System.out.println("printing address of array");
		System.out.println(arr);
		System.out.println(arr1);
		System.out.println("length of array");
		System.out.println(arr.length);
		System.out.println(arr1.length);
		System.out.println("accessing elements");
		System.out.println(arr1[1]);
		System.out.println(arr1[2]);
		System.out.println(arr1[3]);
		System.out.println(arr1[4]);
		System.out.println(arr1[0]);
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
	
	}

}
