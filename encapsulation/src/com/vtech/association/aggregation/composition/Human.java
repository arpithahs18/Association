package com.vtech.association.aggregation.composition;

public class Human {
	
	private String Name;
	private Iphone17promax iphone17promax;
	private Heart heart;
	
	public Human(String Name, String price, Heart heart) {
		super();
		this.Name=Name;
		this.iphone17promax=new Iphone17promax(price);
		this.heart=heart;
	}
	
	public void display() {
		System.out.println("Human Name:"+this.Name);
		System.out.println("Pumping :"+this.heart.getPumping());
		System.out.println("Iphone17promax Name:"+this.iphone17promax.getPrice());
	}
}
