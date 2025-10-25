package com.vtech.abstraction.interfacees;

public class ICICIATM implements ATM {
    public void withdraw() {
        System.out.println("ICICI ATM: Amount Withdrawn");
    }
    public void deposit() {
        System.out.println("ICICI ATM: Amount Deposited");
    }
    public void checkBalance() {
        System.out.println("ICICI ATM: Checking Balance");
    }
}