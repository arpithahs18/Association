package com.vtech.polymorphism;

public class RBIBankRunner {
	 public static void main(String[] args) {
	        
	        RBI rbi = new RBI();
	        rbi.BankInterest();  

	        
	        Bank bank = new Bank();
	        bank.BankInterest();  
	        
	        RBI rbiBank = new Bank();
	        rbiBank.BankInterest();  
	 }

}
