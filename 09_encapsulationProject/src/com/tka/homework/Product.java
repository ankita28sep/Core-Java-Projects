package com.tka.homework;

public class Product {

	private String brand;
	private String name;
	private float price;
	public Product() {
		super();
	}
	public Product(String brand, String name, float price) {
		super();
		this.brand = brand;
		this.name = name;
		this.price = price;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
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
		return "Product brand=" + brand + ", name=" + name + ", price=" + price ;
	}
	
}
