package com.vtech.abstraction.interfacees;

public class SBIATM implements ATM {
    public void withdraw() {
        System.out.println("SBI ATM: Amount Withdrawn");
    }
    public void deposit() {
        System.out.println("SBI ATM: Amount Deposited");
    }
    public void checkBalance() {
        System.out.println("SBI ATM: Checking Balance");
    }

}