package com.vtech.association.aggregation.composition;

public class Engine {
	private String model;
	
	public Engine(String model){
		this.model=model;
	}
	void start() {
		System.out.println("Engine Model"+model);
	}

}
