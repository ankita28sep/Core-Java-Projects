package com.tka.june12;

import java.io.Serializable;

public class Flower implements Serializable {
	private String name;
	private String color;
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Flower() {
		super();
	}

	public Flower(String name, String color) {
		super();
		this.name = name;
		this.color = color;
	}
	
	@Override
	public String toString() {
		return "Flower [name=" + name + ", color=" + color + "]";
	}
	
}
