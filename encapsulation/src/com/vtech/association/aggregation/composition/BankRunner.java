package com.vtech.association.aggregation.composition;

public class BankRunner {

	public static void main(String[] args) {
		Account account=new Account("saving");
		Bank bank=new Bank("canara","Arpitha",account);
		bank.display();
	}

}
