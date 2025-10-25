package com.vtech.polymorphism.overriding;

public class Runner {
	public static void main(String[] args) {
		Teacher teach=new Teacher();
		teach.teaches();
		
		Teacher maths=new MathsTeacher();
		maths.teaches();
	}

}
