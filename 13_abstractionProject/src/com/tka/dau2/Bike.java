package com.tka.dau2;

import com.tka.entity.Vehicle;

public class Bike extends Vehicle {
	 
	boolean hasgear;

	public boolean isHasgear() {
		return hasgear;
	}

	public void setHasgear(boolean hasgear) {
		this.hasgear = hasgear;
	}
	@Override
	public void displayDetails() {
		System.out.println("Vehicle no = "+getvNO());
		System.out.println("Vehicle brand ="+getBrand());
		System.out.println("car owner = "+getOwnerName());
		System.out.println("bike has gear = "+isHasgear() );
		
	}
}
