package com.vtech.association.aggregation.composition;

public class Car {
	private String carName;
	private Engine engine;
	 Driver driver;
	
	public Car( String carName, String  model, Driver driver) {
		this.carName=carName;
		this.engine=new Engine(model);
		this.driver=driver;
	}
	
	public void showDetails() {
		System.out.println("\n Car:"+carName);
		System.out.println("Driver:"+driver);
		engine.start();
	}
}
