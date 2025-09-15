package com.tka.sep7;

public class players {
	
	
private String name;
private int jr_number;
private String spacilization;
private int runs;
private int wickets;

private String team_name;



public players() {
	super();
	

}

public players(String name, int jr_number, String spacilization, int wickets, int runs, String team_name) {
	super();
	this.name = name;
	this.jr_number = jr_number;
	this.spacilization = spacilization;
	this.wickets = wickets;
	this.runs = runs;
	this.team_name = team_name;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public int getJr_number() {
	return jr_number;
}

public void setJr_number(int jr_number) {
	this.jr_number = jr_number;
}

public String getSpacilization() {
	return spacilization;
}

public void setSpacilization(String spacilization) {
	this.spacilization = spacilization;
}

public int getWickets() {
	return wickets;
}

public void setWickets(int wickets) {
	this.wickets = wickets;
}

public int getRuns() {
	return runs;
}

public void setRuns(int runs) {
	this.runs = runs;
}

public String getTeam_name() {
	return team_name;
}

public void setTeam_name(String team_name) {
	this.team_name = team_name;
}

@Override
public String toString() {
	return "players [name=" + name + ", jr_number=" + jr_number + ", spacilization=" + spacilization + ", runs=" + runs
			+ ", wickets=" + wickets + ", team_name=" + team_name + "]";
}
}