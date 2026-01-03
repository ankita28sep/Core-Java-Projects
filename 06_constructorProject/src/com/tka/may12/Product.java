package com.tka.may12;

public class Product {
	int id;
	String name;
	double price;
	String category;
	//zero para
	Product(){
		System.out.println("Zero para constructor");
	}
	Product(int i){
		id=i;
	}
	Product(int i,String n){
		id=i;
		name=n;
	}
	Product(int i,String n,double p){
		id=i;
		name=n;
		price=p;
	}
	Product(int i,String n,double p,String c){
		id=i;
		name=n;
		price=p;
		category=c;
	}
	void display() {
		System.out.println("product id: "+id);
		System.out.println("product name: "+name);
		System.out.println("product price: "+price);
		System.out.println("product category: "+category);
	}
}

