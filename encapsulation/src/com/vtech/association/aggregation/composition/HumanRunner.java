package com.vtech.association.aggregation.composition;

public class HumanRunner {
	
	public static void main(String[] args) {
		Heart heart=new Heart("blood");
		Human human=new Human("shush","175000",heart);
		human.display();
	}
}