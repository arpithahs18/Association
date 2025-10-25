package com.vtech.association;

public class AssociationRunner {
	public static void main(String[] args) {
		Student s=new Student("guru");
		Teacher t= new Teacher("shishya");
		Department d = new Department("CSE");
				
		System.out.println(s.name+ "belongs to" +d.name);
		System.out.println(t.name+ "teaches" +s.name);
	}
}