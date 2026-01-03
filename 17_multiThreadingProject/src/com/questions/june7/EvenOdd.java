package com.questions.june7;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread.currentThread().setName("MAIN");
		Thread.currentThread().setPriority(1);
		System.out.println("Current thread name is:"+Thread.currentThread().getName());
		oodThread o1=new oodThread();
		o1.setName("ODDTHREAD");
		o1.start();
		evenThread e1=new evenThread();
		e1.setName("EVENTHREAD");
		e1.start();
		
	}

}
