package com.vtech.association.aggregation.composition;

public class Runner {
	public static void main(String[] args) {
		Car car=new Car("bmw","3.0L", null);
		Driver driver=new Driver("Shush");
		
		car.showDetails();
	}
}