package com.tka.entity;

public class Vehicle {
	 int vNO;
	 String brand;
	 String ownerName;
	public int getvNO() {
		return vNO;
	}
	public void setvNO(int vNO) {
		this.vNO = vNO;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	public void displayDetails() {
		System.out.println(vNO);
		System.out.println(brand);
		System.out.println(ownerName);
		
	}
}
