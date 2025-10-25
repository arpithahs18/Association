package com.vtech.abstraction.interfacees;

public class CameraRunner {
	
	public static void main(String[] args) {
        CameraApp s = new Samsung();
        CameraApp i = new Iphone();
        CameraApp o = new OnePlus();

        s.click();
        i.record();
        o.click();
    }
}
