package com.vtech.abstraction.interfacees;

public class ATMRunner {
	
	public static void main(String[] args) {
        ATM atm1 = new SBIATM();
        ATM atm2 = new HDFCATM();
        ATM atm3 = new ICICIATM();

        atm1.withdraw();
        atm2.deposit();
        atm3.checkBalance();
    }
}