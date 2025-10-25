package com.vtech.inheritance.bankloanex;

public class BankLoanRunner {
	
	public static void main(String[] args) {
		homeloan Homeloan = new homeloan(5000, 12, "BTM 2nd Stage");
		Educationloan education = new Educationloan(400000,10,"Btech");
		Goldloan goldloan = new Goldloan(2000000,15,"pure");
		Homeloan.displayBankloan();
		Homeloan.displayhomeloan();
		education.displayEducationloan();
		goldloan.displayGoldloan();
		
		Bankloan loan=new homeloan(10000, 10, "chikkamagaluru");
		loan.displayBankloan();
		
		Bankloan eloan=new Educationloan(100000, 12, "Btech");
		eloan.displayBankloan();
		
		Bankloan gloan=new Goldloan(1000000, 14, "pure");
		gloan.displayBankloan();
	}
}