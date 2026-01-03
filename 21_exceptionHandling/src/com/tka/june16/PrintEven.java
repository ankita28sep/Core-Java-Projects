package com.tka.june16;

public class PrintEven implements Runnable{
	@Override 
	public void run() {
		printEven();
	}
	public synchronized void printEven() {
		//Thread.currentThread().setName("EVEN");
		
		for(int i=0;i<11;i+=2) {
			System.out.println(" EVEN "+Thread.currentThread().getName()+" : "+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
}
