package com.vtech.abstraction.interfacees;

public class Projector implements RemoteControl {
	
	public void powerOn() {
        System.out.println("Projector is turned ON");
    }
    public void powerOff() {
        System.out.println("Projector is turned OFF");
    }
}
