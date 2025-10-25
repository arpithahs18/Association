package com.vtech.abstraction.interfacees;

public class Iphone implements CameraApp {
    public void click() {
        System.out.println("iPhone: Taking high-quality photo");
    }
    public void record() {
        System.out.println("iPhone: Recording cinematic video");
    }
}

