package com.tka.service;

import com.tka.dau1.Car;
import com.tka.dau2.Bike;

public class Test {

	public static void main(String[] args) {
	Bike b1=new Bike();
	b1.setvNO(2024);
	b1.setBrand("splender");
	b1.setOwnerName("Amar");
	b1.setHasgear(true);
	b1.displayDetails();
	Car c1=new Car();
	c1.setvNO(345);
	c1.setOwnerName("aarav");
	c1.setNoOfDoors(4);
	c1.setBrand("Mustang");
	c1.displayDetails();
	}

}
