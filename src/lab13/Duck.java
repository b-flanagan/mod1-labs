package lab13;

public class Duck extends Bird implements Flyable, Swimmable{
	
	public Duck(String name) {
		super(name);
	}
	
	@Override
	public void makeNest() {
		System.out.println("Duck nest made");
	}
	
	@Override
	public void move() {
		System.out.println("Moves like a duck!");
	}
	
	@Override
	public void swim() {
		System.out.println("Swims like a duck!");
	}
	
	@Override
	public void fly() {
		System.out.println("Flies like a duck!");
	}
}
