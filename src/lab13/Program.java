package lab13;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		ArrayList<Animal> animals = new ArrayList<>();
	
		animals.add(new Duck("duck"));
		animals.add(new Penguin("penguin"));
		animals.add(new Fish("fish"));
		
		for(Animal animal : animals) {
			System.out.printf("Name: %s\n", animal.getName());
			animal.move();
			if(animal instanceof Flyable) {
				Flyable flyingAnimal = (Flyable) animal;
				flyingAnimal.fly();
			}
			if(animal instanceof Swimmable) {
				Swimmable swimmingAnimal = (Swimmable) animal;
				swimmingAnimal.swim();
			}
			if(animal instanceof Bird) {
				Bird bird = (Bird) animal;
				bird.makeNest();
			}
			}

	}

}
