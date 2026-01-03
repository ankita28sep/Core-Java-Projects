package com.tka.june6;

import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

public class TestThreadPool {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExecutorService threadservice= Executors.newFixedThreadPool(3);
		for(int i=0;i<7;i++) {
			Job3 j1=new Job3();
			threadservice.submit(j1);
		}
		threadservice.shutdown();
	}

}
