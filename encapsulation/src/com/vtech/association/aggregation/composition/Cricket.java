package com.vtech.association.aggregation.composition;

public class Cricket {
	private String Name;
	private CricketGears cricketgears;
	private Player player;
	
	public Cricket(String Name, String gearsName, Player player) {
		super();
		this.Name=Name;
		this.cricketgears=new CricketGears(gearsName);
		this.player=player;
	}
	
	public void display() {
		System.out.println("Cricket Name:"+this.Name);
		System.out.println("Player Name:"+this.player.getName());
		System.out.println("CricketGears Name:"+this.cricketgears.getGearsName());
	}

}
