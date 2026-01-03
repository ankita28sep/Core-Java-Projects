package com.tka.dau1;

import com.tka.entity.Vehicle;

public class Car extends Vehicle{
	 int noOfDoors;

	public int getNoOfDoors() {
		return noOfDoors;
	}

	public void setNoOfDoors(int noOfDoors) {
		this.noOfDoors = noOfDoors;
	}
	@Override
	public void displayDetails() {
		System.out.println("Vehicle no = "+getvNO());
		System.out.println("Vehicle brand ="+getBrand());
		System.out.println("car owner = "+getOwnerName());
		System.out.println("no of doors = "+getNoOfDoors() );
		
	}
}
