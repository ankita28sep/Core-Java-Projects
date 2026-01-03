package com.tka.controller;

public class Player {
	private int jn;
	private String pname;
	private int runs;
	private int wickets;
	public Player() {
		super();
	}
	public Player(int jn, String pname, int runs, int wickets) {
		super();
		this.jn = jn;
		this.pname = pname;
		this.runs = runs;
		this.wickets = wickets;
	}
	public void display() {
		System.out.println("jn="+jn);
		System.out.println("player name="+pname);
		System.out.println("runs="+runs);
		System.out.println("wickets="+wickets);
		
	}
}
