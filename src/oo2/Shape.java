package oo2;

import java.awt.Color;

public class Shape {
	public static int worldX, worldY, worldW, worldH;
	public int x, y, w, h;
	private int dirX, dirY;
	private ShapeType shapeType;
	private Color colour;
	
	public Shape(int x, int y, int w, int h, int dirX, int dirY, ShapeType shapeType, Color colour) {
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
		this.dirX = dirX;
		this.dirY =dirY;
		this.shapeType = shapeType;
		this.colour = colour;
		
	}
	
//	public Shape(int x, int y, int w, int h) {
//		this(x,y,w,h, 1, 1, ShapeType.Oval, Color.blue);	
//	}
	
	public ShapeType getShapeType() {
		return shapeType;
	}
	
	public Color getColour() {
		return colour;
	}
	
	public static void setWorld(int x, int y, int w, int h) {
		worldX = x;
		worldY = y;
		worldW = w;
		worldH = h;
	}
	
	public void move() {
		x += dirX;
		y += dirY;
		
		if (x < worldX) {
			x = worldX;
			dirX = -dirX;
		}
		
		if (y < worldY) {
			y = worldY;
			dirY = -dirY;
		}
		
		if(x > (worldX + worldW - w)) {
			x = worldX + worldW - w;
			dirX = - dirX;
		}
		
		if(y > worldY + worldH - h) {
			y = worldY + worldH - h;
			dirY = -dirY;
		}
	}
}
