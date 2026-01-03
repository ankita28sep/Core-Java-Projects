package com.tka.june6;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread.currentThread().setName("MINE");
		Thread.currentThread().setPriority(1);
		System.out.println("THIS THREAD NAME "+Thread.currentThread().getName());
		System.out.println("THIS THREAD PRIORITY"+Thread.currentThread().getPriority());
		Job2 j1=new Job2();
		Thread t1=new Thread(j1);
		t1.start();
		System.out.println("hii");
	}

}
