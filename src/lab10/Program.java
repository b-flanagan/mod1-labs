package lab10;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle(10, 10, Color.BLUE, new Point());
		Circle circle = new Circle(5, Color.RED, new Point(1,1));
		Sphere sphere = new Sphere(10, Color.WHITE, new Point(10,10));
		
//		System.out.printf("Rectangle:\n%s",rectangle.getCharacteristics());
//		System.out.printf("Circle:\n%s",circle.getCharacteristics());
//		System.out.printf("Sphere:\n%s",sphere.getCharacteristics());
		
		ArrayList<Shape> shapes = new ArrayList<>();
		
		shapes.add(rectangle);
		shapes.add(sphere);
		shapes.add(circle);
		
		for (Shape shape : shapes) {
			System.out.printf(shape.getCharacteristics());
		}
				
	}

}
