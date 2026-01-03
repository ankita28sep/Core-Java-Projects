package com.tka.jun18;

import java.util.Arrays;
import java.util.List;

public class ReduceMethod {

	public static void main(String[] args) {
		List<Integer>marks=Arrays.asList(89,79,80,95,66,74,92);
		List<Integer>marks1=Arrays.asList(89,55,80,95,66,50,92);
		List<Integer>marks2=Arrays.asList(90,79,78,95,67,74,88);
		int sum=marks.stream().reduce(0, (a,b)->a+b);
		System.out.println(sum);
		int sum1=marks1.stream().reduce(sum, (a,b)->a+b);
		System.out.println(sum1);
		int sum2=marks1.stream().reduce(sum1, (a,b)->a+b);
		System.out.println(sum2);
		
		
	}

}
