package com.vtech.association.aggregation.composition;

public class CricketRunner {
	
	public static void main(String[] args) {
		Player player=new Player("Dhoni");
		Cricket cricket=new Cricket("India","helmet",player);
		cricket.display();
	}
}