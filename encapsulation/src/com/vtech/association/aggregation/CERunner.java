package com.vtech.association.aggregation;

public class CERunner {
	public static void main(String[] args) {
		company c = new company("chitrayana");
		Employee E = new Employee("Priya");
		
		System.out.println(c.name+" belongs to "+E.name);
	}

}