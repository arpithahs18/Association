package com.vtech.association.aggregation.composition;

public class MovieRunner {
	
	public static void main(String[] args) {
		Scene scene=new Scene("breakup");
		Movie movie=new Movie("Google","yograjbhat",scene);
		movie.display();
	}

}
