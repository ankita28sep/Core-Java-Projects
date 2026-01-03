package com.tka.june16;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestThreadPool {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName()+" started");
		ExecutorService n = Executors.newFixedThreadPool(5);
		PrintEven even=new PrintEven();
		PrintOdd odd=new PrintOdd();
		
		for(int i=1;i<6;i++) {
			n.submit(even);
			n.submit(odd);
		}

	}

}
