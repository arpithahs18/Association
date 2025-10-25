package com.vtech.inheritance;

public class Android extends mobile{
	private double androidVersion;
	
	public Android() {
		System.out.println("Android is created...");
		
	}
	public Android(String name) {
		super(name);
	}
	
	public Android(String name,String brand) {
		super(name,brand);
	}
	public Android(String name,String brand,double price, double androidVersion) {
		super(name,brand,price);
		this.androidVersion=androidVersion;
	}
	public double getandroidVersion() {
		return androidVersion;
		
	}
	public double getAndroidVersion() {
		return androidVersion;
	}
	public void setAndroidVersion(double androidVersion) {
		this.androidVersion = androidVersion;
	}
	
	public void displayAndroid() {
		super.displaymobile();
		System.out.println("Android Version:"+this.getandroidVersion());
	}
}