package com.vtech.polymorphism;

public class VehicleRunner {
	    public static void main(String[] args) {
	        Vehicle v1 = new Petrol();
	        v1.start();  
	        
	        Vehicle v2 = new ElectricCar();
	        v2.start();
	    }
}
