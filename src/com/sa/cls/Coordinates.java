package com.sa.cls;

public record Coordinates(int x,int y) {
	//Canonical constructor
	public Coordinates() {
		this(0, 0);
	}
	public Coordinates(int z,int x,int y) {
		this(x,y);
	}
}
