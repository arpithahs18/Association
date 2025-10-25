package com.vtech.association.aggregation.composition;

public class Scene {
private String sceneName;
	
	public Scene(String sceneName) {
		super();
		this.sceneName=sceneName;
	}
	public String getSceneName() {
		return sceneName;
	}
	public void setSceneName(String sceneName) {
		this.sceneName=sceneName;
	}
}