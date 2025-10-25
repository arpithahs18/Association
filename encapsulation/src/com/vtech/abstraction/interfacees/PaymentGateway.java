package com.vtech.abstraction.interfacees;

public interface PaymentGateway {

	void processPayment(double amount);//abstract method
	
	default void generateReceipt(double amount) {
		log("Generating Receipt....");
		System.out.println("Thanks for shoping with us,total amount is:"+ amount);
	}
	
	static boolean validatePaymentId(String id) {
		log("validating payment id...");
		return id!=null && id.startsWith("PAY")&& id.length()>5;
	}
	
	private static void log(String msg) {
		System.out.println("[payment log]"+msg);
	}
}