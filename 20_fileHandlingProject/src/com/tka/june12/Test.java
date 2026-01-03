package com.tka.june12;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Test {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
	String filepath="/C://Users/Shree/Desktop/flower.ser/";
		
		
		Flower s1=new Flower("Lotus","pink");
		Flower s2=new Flower("rose","red");
		Flower s3=new Flower("sunflower","yellow");
		FileOutputStream fos=new FileOutputStream(filepath) ;
		ObjectOutputStream oos=null;
		oos=new ObjectOutputStream (fos);
		oos.writeObject(s1);
		oos.writeObject(s2);
		oos.writeObject(s3);
		System.out.println("Object written sucessfully!");
		oos.close();
		fos.close();
	}

}
