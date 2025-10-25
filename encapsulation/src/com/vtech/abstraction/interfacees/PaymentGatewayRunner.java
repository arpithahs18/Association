package com.vtech.abstraction.interfacees;

public class PaymentGatewayRunner {
	
	public static void main(String[] args) {
		UpiPaymentGateway Upi = new UpiPaymentGateway();
		Upi.processPayment(500);
		Upi.generateReceipt(500);
		
		CardPayment card=new CardPayment();
		card.processPayment(5000);
		card.generateReceipt(5000);
		System.out.println("Is valid ID?"+PaymentGateway.validatePaymentId("PAY1234"));
	}
}
