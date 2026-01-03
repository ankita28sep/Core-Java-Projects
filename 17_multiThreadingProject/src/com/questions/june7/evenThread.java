package com.questions.june7;

public class evenThread extends Thread{
	@Override
	public void run() {
		System.out.println("This thread name is: "+Thread.currentThread().getName());
		System.out.println("even numbers from 1 to 20");
		for(int i=2;i<20;i+=2) {
			System.out.println(i);
		}
		try {
			Thread.sleep(300);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
}
}