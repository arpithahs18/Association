package com.vtech.inheritance.bankloanex;

public class Educationloan extends Bankloan {
	String course;
	
	public Educationloan(double loanAmount, double interestRate, String course) {
		super(loanAmount,interestRate);
		this.course=course;
	}
	
	public void displayEducationloan() {
		System.out.println("course:"+this.course);
	}

}
