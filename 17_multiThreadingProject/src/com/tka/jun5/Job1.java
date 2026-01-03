package com.tka.jun5;

public class Job1 extends Thread {
	@Override
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println("thread name:"+Thread.currentThread().getName());
		System.out.println("ANKITA");
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		}
	}
	
}
