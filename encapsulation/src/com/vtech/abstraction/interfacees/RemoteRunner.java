package com.vtech.abstraction.interfacees;

public class RemoteRunner {
	
	public static void main(String[] args) {
        RemoteControl tv = new TV();
        RemoteControl projector = new Projector();
        RemoteControl ac = new AC();

        tv.powerOn();
        projector.powerOn();
        ac.powerOff();
    }
}


