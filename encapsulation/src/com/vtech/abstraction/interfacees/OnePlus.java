package com.vtech.abstraction.interfacees;

public class OnePlus implements CameraApp {
    public void click() {
        System.out.println("OnePlus: Clicking portrait photo");
    }
    public void record() {
        System.out.println("OnePlus: Recording 4K video");
    }
}