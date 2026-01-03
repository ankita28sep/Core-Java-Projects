package com.ipl.teams;

public class TeamRCB {
	String name;
	private int jn;
	private int runs;
	private int wickets;
	public static  String team="RCB";
	public static int  titles=0;
	public TeamRCB() {
		super();
	}
	public TeamRCB(String name, int jn, int runs, int wickets) {
		super();
		this.name = name;
		this.jn = jn;
		this.runs = runs;
		this.wickets = wickets;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getJn() {
		return jn;
	}
	public void setJn(int jn) {
		this.jn = jn;
	}
	public int getRuns() {
		return runs;
	}
	public void setRuns(int runs) {
		this.runs = runs;
	}
	public int getWickets() {
		return wickets;
	}
	public void setWickets(int wickets) {
		this.wickets = wickets;
	}
	public static String getTeam() {
		return team;
	}
	
	public static int getTitles() {
		return titles;
	}
	
		
}
