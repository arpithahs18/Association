package com.vtech.inheritance.bankloanex;

public class Bankloan {
	double loanAmount;
	double interestRate;
	
	public Bankloan(double loanAmount,double interestRate) {
		this.loanAmount=loanAmount;
		this.interestRate=interestRate;
	}
	
	public void displayBankloan() {
		System.out.println("Loan Amount:"+this.loanAmount);
		System.out.println("Interest Rate:"+this.interestRate);
	}
}
