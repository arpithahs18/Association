package com.vtech.association.aggregation;

public class Car {
	String name;
	private Driver driver;
	public Car(Driver driver) {
		this.driver=driver;
	}
		
		public Car(String name) {
			this.name=name;
	}
}