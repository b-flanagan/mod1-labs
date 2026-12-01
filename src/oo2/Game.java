package oo2;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;
import javax.swing.*;


public class Game extends Canvas {
	public static void main(String[] args) {
		new Game();
	}

// create an array of 3 balls 
// call this array balls
	
	ArrayList<Shape> shapes = new ArrayList<>();
	
	Game() {
		
		Shape.setWorld(0, 0, 300, 300);
		
		
		shapes.add(new Shape(0, 0, 20, 20, 2, 2, ShapeType.Oval, Color.blue));
		shapes.add(new Shape(50, 50, 20, 20, 1, 3, ShapeType.RoundRectangle, Color.black));
		shapes.add(new Shape(150, 125, 20, 20, 3, 1, ShapeType.Rectangle, Color.yellow));
		

		
		
		JFrame frame = new JFrame();
		this.setSize(400, 400);
		frame.add(this);
		frame.pack();
		frame.setVisible(true);
			
		Timer t = new Timer();
		TimerTask tt = new TimerTask() {
			@Override
			public void run() {
				draw();
			}
		};

		t.schedule(tt, 0, 50);

		
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				t.cancel();
				tt.cancel();
			}
		});
	}

	public void draw() {
		for (Shape shape : shapes) {
			shape.move();
		}
	// call the move() method of each balls
	// Tip: use an enhanced for loop to pick 
	//	  each ball in the balls array.
		this.repaint();
	}
	
	public void paint(Graphics g) {
		g.drawRect(Shape.worldX, Shape.worldY, Shape.worldW, Shape.worldH);
		// draw each ball in balls array
		// Tip: See these examples of using the Graphics object
		g.setColor(Color.RED);
		g.fillRect(Shape.worldX, Shape.worldY, Shape.worldW, Shape.worldH);
		
		for(Shape s : shapes) {
			if (s.getShapeType() == ShapeType.RoundRectangle) {
				g.drawRoundRect(s.x, s.y, s.w, s.h, 5, 5);
				g.setColor(s.getColour());
				g.fillRoundRect(s.x, s.y, s.w, s.h, 5, 5);
			}
			else if(s.getShapeType() == ShapeType.Rectangle) {
				g.drawRect(s.x, s.y, s.w, s.h);
				g.setColor(s.getColour());
				g.fillRect(s.x, s.y, s.w, s.h);
			}
			else if(s.getShapeType() == ShapeType.Oval) {
				g.drawOval(s.x, s.y, s.w, s.h);
				g.setColor(s.getColour());
				g.fillOval(s.x, s.y, s.w, s.h);
			}
		}
	}
}

