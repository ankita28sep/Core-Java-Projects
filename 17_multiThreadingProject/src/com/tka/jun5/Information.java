package com.tka.jun5;

public class Information extends Thread {
	@Override
	public void run() {
		System.out.println( " This thread name is : "+Thread.currentThread().getName());
		System.out.println(" This thread priority is: "+Thread.currentThread().getPriority());
		 System.out.println("sum is the addition of two numbers") ;
		int a=5;
		int b=8;
		 System.out.println(a+b);
		 try {
			Thread.sleep(50);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 System.out.println(Thread.currentThread().getName()+" is ended");
			
		}
		
	}
	


