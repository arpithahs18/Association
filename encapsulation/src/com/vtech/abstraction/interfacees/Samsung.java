package com.vtech.abstraction.interfacees;

public class Samsung implements CameraApp {
    public void click() {
        System.out.println("Samsung: Capturing photo");
    }
    public void record() {
        System.out.println("Samsung: Recording video");
    }
} 