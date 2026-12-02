package lab10;

import java.awt.Color;
import java.awt.Point;

public class Sphere extends Circle {
	
	public Sphere(double radius, Color colour, Point position) {
		super(radius, colour, position);
	}
	
	public double getVolume() {
		return Math.PI * Math.pow(getRadius(), 3);
	}
	
	@Override
	public String getCharacteristics() {
		return super.getCharacteristics() + String.format("Volume: %.2f\n", getVolume());
	}
}
