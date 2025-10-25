package com.vtech.abstraction.interfacees;

public class HDFCATM implements ATM {
    public void withdraw() {
        System.out.println("HDFC ATM: Amount Withdrawn");
    }
    public void deposit() {
        System.out.println("HDFC ATM: Amount Deposited");
    }
    public void checkBalance() {
        System.out.println("HDFC ATM: Checking Balance");
    }
}