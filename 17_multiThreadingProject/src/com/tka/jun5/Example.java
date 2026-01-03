package com.tka.jun5;

public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main thread started");
		Thread.currentThread().setName("TESTthread");
		System.out.println("Current thread name is :"+Thread.currentThread().getName());
		Information t1=new Information();
		t1.setName("thread t1");
		
		t1.start();
		System.out.println("substraction of two numbers");
		int a=4;
		int b= 2;
		int sub=a-b;
		System.out.println("a-b="+sub);
		System.out.println( "Priority of this thread " +Thread.currentThread().getName()+" is "+Thread.currentThread().getPriority());
		
	}

}
