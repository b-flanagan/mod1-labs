package lab6;

import java.util.Random;

public class Program {

	public static void main(String[] args) {
		Vehicle[] vehicles = new Vehicle[3];
		

		vehicles[0] = new Vehicle(0, 1, "Lewis");
		vehicles[1] = new Vehicle(0, 2, "Max");
		try {
			vehicles[2] = new Vehicle(0, 3, "Lando");
		}
		catch(IllegalArgumentException ex) {
			System.out.println("Cannot create vehicle");
		}
		
		
		
		race(vehicles, 1000);
		
	}
		
	public static void race(Vehicle[] vehicles, int distance) {
		Random rand = new Random();
		
		boolean raceNotFinished = true;
		while (raceNotFinished) {
			for (Vehicle vehicle : vehicles) {
				vehicle.accelerate(rand.nextInt(10)+1);
				System.out.printf(vehicle.getDetails());
				
				if (vehicle.distanceTravelled > distance) {
					System.out.printf("%s is the winner!", vehicle.driverName);
					raceNotFinished = false;
					break;
				}
			}
		}
	}
	
}
