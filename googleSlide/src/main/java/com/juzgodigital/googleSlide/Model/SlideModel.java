package com.juzgodigital.googleSlide.Model;

public class SlideModel {
    private double X;
    private double Y;
    private double width;
    private double height;
    private double rotation;
    
	public SlideModel(double x, double y, double width, double height, double rotation) {
		super();
		X = x;
		Y = y;
		this.width = width;
		this.height = height;
		this.rotation = rotation;
	}
	
	public double getX() {
		return X;
	}
	public void setX(double x) {
		X = x;
	}
	public double getY() {
		return Y;
	}
	public void setY(double y) {
		Y = y;
	}
	public double getWidth() {
		return width;
	}
	public void setWidth(double width) {
		this.width = width;
	}
	public double getHeight() {
		return height;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	public double getRotation() {
		return rotation;
	}
	public void setRotation(double rotation) {
		this.rotation = rotation;
	}
    
	@Override
	public String toString() {
	    return String.format(
	        "SlideModel[x=%.2f, y=%.2f, width=%.2f, height=%.2f, rotation=%.2f]",
	        this.X, this.Y, this.width, this.height, this.rotation
	    );
	}

}

