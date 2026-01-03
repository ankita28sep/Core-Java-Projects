package com.tka.homework;

public class Fruit {
	private String name;
	private int amt;
	private float price;
	private String color;
	public Fruit() {
		super();
	}
	public Fruit(String name, int amt, float price, String color) {
		super();
		this.name = name;
		this.amt = amt;
		this.price = price;
		this.color = color;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAmt() {
		return amt;
	}
	public void setAmt(int amt) {
		this.amt = amt;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	@Override
	public String toString() {
		return "Friut name=" + name + ", amt=" + amt + ", price=" + price + ", color=" + color ;
	}
	
}
