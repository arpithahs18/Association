package com.vtech.abstraction.interfacees;

public class CardPayment implements PaymentGateway{
	
	public void processPayment(double amount) {
		System.out.println("Processing Card payment of INR:"+amount);
	}

}
