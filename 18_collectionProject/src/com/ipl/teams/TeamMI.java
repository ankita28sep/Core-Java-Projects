package com.ipl.teams;

public class TeamMI {
	String name;
	private int jn;
	private int runs;
	private int wickets;
	public static  String team="MI";
	public static int  titles=5;
		
	public static void setTitles(int titles) {
		TeamMI.titles = titles;
	}
	public TeamMI() {
		super();
	}
	public TeamMI(String name, int jn, int runs, int wickets) {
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
	public String getTeam() {
	return team;
	}
	public int getTitiles() {
		return titles;
	}
}
