package com.tka.june4;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []marks= {67,74,87,98,56,88};
		int []arr= {23,45,67,43,98,12}; 
		int topper=Topper.topperMarks(marks);
		System.out.println("array sorting by using Array.sort()method");
		System.out.println(arraySortMethods.sortMethod(arr));
		System.out.println("array sorting by using BUBBLE sort method");
		int[]sorted=arraySortMethods.BubbleSort(arr);
		for(int i=0;i<sorted.length;i++)
		System.out.print(sorted[i]+" ");

		
		}

	
		}
	
		

