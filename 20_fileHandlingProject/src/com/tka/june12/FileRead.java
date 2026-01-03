package com.tka.june12;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class FileRead {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		String filepath="/C://Users/Shree/Desktop/flower.ser/";
		
		FileInputStream fos=null ;
		ObjectInputStream oos=null;
		Flower s=null;
		fos=new FileInputStream(filepath);
		oos=new ObjectInputStream (fos);
	for(int i=0;i<3;i++) {
		s= (Flower) oos.readObject();
		System.out.println("Object read sucessfully!");
		System.out.println(s.getName());
		System.out.println(s.getColor());
	}
		
		oos.close();
		fos.close();
	}

}
