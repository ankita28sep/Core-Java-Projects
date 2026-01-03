package com.questions.june7;

public class Counter implements Runnable{
     private  String name;
     Counter(String name){
    	 System.out.println("this thread="+Thread.currentThread().getName());
 		System.out.println("cunsrtuctor called");
 		this.name=name;
 	}
	public synchronized String getName() {
		return name;
	}
	public synchronized void setName(String name) {
		this.name=name;
		System.out.println(name);
	}
@Override
	public void run() {
	System.out.println("This player name is: "+getName() );
	
	System.out.println("this thread name is"+Thread.currentThread().getName());
	
	
	
	try {
		Thread.sleep(300);
	} catch (InterruptedException e) {
	
		e.printStackTrace();
	}setName(name);
	
}

}
