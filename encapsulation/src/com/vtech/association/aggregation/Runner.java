package com.vtech.association.aggregation;

public class Runner {
	public static void main(String[] args) {
		Teacher t = new Teacher("Guru");
		Department d = new Department("CSE" ,t);
		d.display();
		
		Library library = new Library("rich dad,poor dad");
		library.showBook();
		
		Home home=new Home("Bed room");
		home.showRoom();
		
		Human h = new Human();
		h.startpump();
	}
}