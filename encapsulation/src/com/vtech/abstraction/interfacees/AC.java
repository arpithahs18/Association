package com.vtech.abstraction.interfacees;

public class AC implements RemoteControl {
    public void powerOn() {
        System.out.println("AC is turned ON");
    }
    public void powerOff() {
        System.out.println("AC is turned OFF");
    }
}

