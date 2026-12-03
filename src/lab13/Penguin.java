package lab13;

public class Penguin extends Bird implements Swimmable {
	
	public Penguin(String name) {
		super(name);
	}
	
	@Override
	public void makeNest() {
		System.out.println("Penguin nest made");
	}
	
	@Override
	public void move() {
		System.out.println("Moves like a penguin!");
	}
	
	@Override
	public void swim() {
		System.out.println("Swims like a penguin!");
	}
}
