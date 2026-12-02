package lab10;

import java.awt.Color;
import java.awt.Point;

public class Rectangle extends Shape {
	private double sideA, sideB;
	
	public Rectangle(double sideA, double sideB, Color colour, Point position) {
		super(colour, position);
		this.sideA = sideA;
		this.sideB = sideB;
	}
	
	public double getArea() {
		return sideA * sideB;
	}
	
	public double getCircumference() {
		return 2 * (sideA + sideB);
	}
	
	@Override
	public String getCharacteristics() {
		return super.getCharacteristics() + String.format("Side A: %.2f\nSide B: %.2f\nArea: %.2f\nCircumference: %.2f\n", sideA, sideB, getArea(), getCircumference());
	}

}
