package com.tka.june4;

import java.util.Arrays;

//method 1 USING ARRAYS.SORT METHOD
public class arraySortMethods {
	public static int sortMethod(int[] arr) {
		Arrays.sort(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

		return 0;

	}

	// METHOD 2 BUBBLE SORT
	public static int [] BubbleSort(int[] arr) {
		for (int i = 0; i < arr.length - 1; i++) {

			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;

				}

			}

		}
		return arr;
	}
}