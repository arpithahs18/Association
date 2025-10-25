package com.vtech.association.aggregation;

public class CDRunner {
	public static void main(String[] args) {
		Car c=new Car("BMW");
		Driver d= new Driver("akshay");
		
		System.out.println(c.name +" belongs to "+ d.name);
		
		
	}
}
