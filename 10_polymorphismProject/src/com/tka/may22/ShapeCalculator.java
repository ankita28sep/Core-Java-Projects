package com.tka.may22;

public class ShapeCalculator {

	public void calArea(int radius) {
		double area=radius*radius*3.14;
		System.out.println("Area of circle is: "+area);
	}
	public void calArea(int length,int breadth) {
		double area=length*breadth;
		System.out.println("Area of rectangle is: "+area);
	}
	public void calArea(double height,double base) {
		double area=height*base*1/2;
		System.out.println("Area of triangle is: "+area);
	}
}
