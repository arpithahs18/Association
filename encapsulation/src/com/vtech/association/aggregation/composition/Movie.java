package com.vtech.association.aggregation.composition;

public class Movie {

	private String MovieName;
	private Director director;
	private Scene scene;
	
	public Movie(String MovieName, String name, Scene scene) {
		super();
		this.MovieName=MovieName;
		this.director=new Director(name);
		this.scene=scene;
	}
	
	public void display() {
		System.out.println("Movie Name:"+this.MovieName);
		System.out.println("Director Name:"+this.director.getName());
		System.out.println("Scene Name:"+this.scene.getSceneName());
	}
}
