package com.vtech.association.aggregation;

public class Home {
	
	private Room room;
	
	public Home(String name) {
		room = new Room(name);
	}
	
	public void showRoom() {
		System.out.println("Room:"+room.name);
	}
}
