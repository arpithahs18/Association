package com.vtech.association.aggregation.composition;

public class Bank {
	private String bankName;
	private Customer customer;
	private Account account;
	
	public Bank(String bankName, String name, Account account) {
		super();
		this.bankName=bankName;
		this.customer=new Customer(name);
		this.account=account;
	}
	
	public void display() {
		System.out.println("Bank Name:"+this.bankName);
		System.out.println("Customer Name:"+this.customer.getName());
		System.out.println("Account Name:"+this.account.getName());
	}
}
