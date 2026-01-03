package com.questions.june7;

public class oodThread extends Thread {
	@Override
	public void run() {
		System.out.println("This thread name is: "+Thread.currentThread().getName());
		System.out.println("odd numbers from 1 to 20");
		for(int i=1;i<20;i+=2) {
			System.out.println(i);
		}
		try {
			Thread.sleep(300);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

}
