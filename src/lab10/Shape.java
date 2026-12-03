package lab10;

import java.awt.Color;
import java.awt.Point;

public abstract class Shape {
	private Color colour;
	private Point position;
	
	public Shape(Color colour, Point position) {
		this.colour = colour;
		this.position = position;
	}
	
	public Color getColour() {
		return colour;
	}
	
	public Point getPosition() {
		return position;
	}
	
	public String getCharacteristics(){
		return String.format("Colour: %s\nPosition: (%d, %d)\n", colour, position.x, position.y);
	}
	
	public void setColour(Color colour) {
		this.colour = colour;
	}
		
	public void setPosition(Point position) {
		this.position = position;
	}
}
