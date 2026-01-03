package com.questions.june7;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Players {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ExecutorService t1=Executors.newFixedThreadPool(4);
		 {
		Counter p1= new Counter("SURYA");
		
		t1.submit(p1);
		Counter p2= new Counter("Rohit Sharma");
		t1.submit(p2);
		p1.setName("virat");
		t1.submit(p1);
		
	
		}
	}
}
