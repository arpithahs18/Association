package com.vtech.association.aggregation.composition;

public class Department {

	private String deptName;
	
	public Department(String deptName) {
		super();
		this.deptName=deptName;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName=deptName;
	}
}
