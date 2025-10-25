package com.vtech.association.aggregation.composition;

public class Company {

	private String companyName;
	private Address address;
	private Employee employee;
	
	public Company(String companyName, String name, Employee employee) {
		super();
		this.companyName=companyName;
		this.address=new Address(name);
		this.employee=employee;
	}
	
	public void display() {
		System.out.println("Company Name:"+this.companyName);
		System.out.println("Address Name:"+this.address.getName());
		System.out.println("Employee Name:"+this.employee.getempName());
	}
}
