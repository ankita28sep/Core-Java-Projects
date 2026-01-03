package com.tka.june6;

public class Job3 implements Runnable {
	@Override
	public void run() {
		int[] num= {1,44,9,86,57};
		m1(num);
	}
	public   void m1(int[]c){
		System.out.println("Job started by "+Thread.currentThread().getName());
		try {
			
		 Thread.sleep(700);
		 
			int a=10;
			int b=9;
			int sum=a+b;
			System.out.println("sum of "+a+" "+b+" is "+sum);
			for(int i=0;i<=c.length;i++) {
				System.out.println(c[i]);
				
			}System.out.println("Job finished by "+Thread.currentThread().getName());
	 
			} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
}
}
