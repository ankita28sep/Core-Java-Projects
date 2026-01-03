package com.tka.jun5;

public class Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.out.println("main thread started");
		System.out.println( "THREAD NAME:"+Thread.currentThread().getName());
		Job1 t1=new Job1();
		t1.setName("AMAZON");
		t1.setPriority(Thread.MAX_PRIORITY);
		t1.start();
		for(int i=0;i<5;i++) {
			System.out.println("KUDALE");
			Thread.sleep(500);
		}
		 System.out.println("main thread completed");  
	}
	       

}
