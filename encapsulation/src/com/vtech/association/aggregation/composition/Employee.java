package com.vtech.association.aggregation.composition;

public class Employee {
	private String empName;
	
	public Employee(String empName) {
		super();
		this.empName=empName;
	}
	public String getempName() {
		return empName;
	}
	public void setempName(String empName) {
		this.empName=empName;
	}
}