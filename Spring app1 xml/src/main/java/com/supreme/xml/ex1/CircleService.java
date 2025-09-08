package com.supreme.xml.ex1;

public class CircleService { //dependency consumer
	//Circle c = new HollowCircle(); //dependency tight coupling
	Circle c;
	public Circle getC() {
		return c;
	}
	public void setC(Circle c) {
		this.c = c;
	}
	public CircleService(Circle c) {
	super();
	this.c = c;
}
	public CircleService() {
		super();
		// TODO Auto-generated constructor stub
	}
	public void drawCircle() {
		c.drawCircle();
	}
}
