package com.tka.june16;

public class PrintOdd implements Runnable{
	@Override 
	public void run() {
		printOdd();
	}
	public synchronized void 	printOdd() {
		for(int i=1;i<11;i+=2) {
			System.out.println("ODD "+Thread.currentThread().getName()+" : "+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
}
