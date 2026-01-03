package com.tka.may21;

public class Player {
	
	private int jn;
	private String name;
	private int runs;
	private int wickets;
	private String team;
	Player(){
		
	}
	Player(int j,String n,int r,int w,String t){
		jn=j;
		name=n;
		runs=r;
		wickets=w;
		team=t;
	}
	public void setJn(int j) {
		jn=j;
	}
	public int getJn() {
		return jn;
	}
	public String getName() {
		return name;
	}
	public void setName(String n) {
		name=n;
	}
	public void setRuns(int r) {
		runs=r;
	}
	public int getRuns() {
		return runs;
	}
	
	public int getWicket() {
		return wickets;
	}
	public void setWickets(int w) {
		wickets=w;
	}
	public void  setTeam(String t) {
		team=t;
	}
	public String getTeam() {
		return team;
	}
	
	@Override
	public String toString() {
		return "Player jn=" + jn + ", name=" + name + ", team=" + team  ;
	}
	
}
