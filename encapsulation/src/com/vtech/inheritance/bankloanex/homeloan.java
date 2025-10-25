package com.vtech.inheritance.bankloanex;

public class homeloan extends Bankloan {
	
	String siteLocation;
	
	public homeloan (double loanAmount,double interestRate, String siteLocation) {
		super(loanAmount,interestRate);
		this.siteLocation=siteLocation;
	}
	public void displayhomeloan() {
		System.out.println("Site Location:"+this.siteLocation);
	}

}
