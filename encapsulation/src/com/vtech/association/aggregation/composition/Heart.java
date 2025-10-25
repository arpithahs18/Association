package com.vtech.association.aggregation.composition;

public class Heart {

private String pumping;
	
	public Heart() {
		
	}

	public Heart(String pumping) {
		super();
		this.pumping=pumping;
	}
	public String getPumping() {
		return pumping;
	}
	public void setPumping(String pumping) {
		this.pumping=pumping;
	}
}
