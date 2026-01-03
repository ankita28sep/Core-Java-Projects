package com.tka.homework;

public class Mobile {

	private String brand;
	private int modelNo;
	private String name;
	private float price;
	public Mobile() {
		super();
	}
	public Mobile(String brand, int modelNo, String name, float price) {
		super();
		this.brand = brand;
		this.modelNo = modelNo;
		this.name = name;
		this.price = price;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getModelNo() {
		return modelNo;
	}
	public void setModelNo(int modelNo) {
		this.modelNo = modelNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Mobile brand=" + brand + ", modelNo=" + modelNo + ", name=" + name + ", price=" + price ;
	}
	
}
