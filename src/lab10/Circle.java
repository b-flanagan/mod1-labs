package lab10;

import java.awt.Color;
import java.awt.Point;

public class Circle extends Shape{
	private double radius;
	
	public Circle(double radius, Color colour, Point position) {
		super(colour, position);
		this.radius = radius;

	}
	
	public double getArea() {
		return Math.PI * Math.pow(radius, 2);
	}
	
	public double getCircumference() {
		return Math.PI * radius;
	}
		
	public double getDiameter() {
		return  2 * radius;
	}
	
	public double getRadius() {
		return radius;
	}
	
	@Override
	public String getCharacteristics() {
		return super.getCharacteristics() + String.format("Radius: %.2f\nArea: %.2f\nCircumference: %.2f\nDiameter: %.2f\n", radius, getArea(), getCircumference(), getDiameter());
	}
	
	public void setRadius(double radius) {
		this.radius = radius;
	}

}


