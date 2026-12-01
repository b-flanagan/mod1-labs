package lab6;

public class Vehicle {
	public static int count = 0;
	public int speed, lane, distanceTravelled;
	public String driverName;
	RegistrationPlate  registrationPlate;
	
	public Vehicle(int speed, int lane, String driverName) {
		this.speed = speed;
		this.lane = lane;
		this.driverName = driverName;
		try {
			registrationPlate = RegistrationPlateFactory. getNextRegistrationPlate();
			count++;
		}
		catch(IllegalArgumentException ex) {
			System.out.println("No more registraion plates");
		}

	}
	
	public void accelerate(int amount) {
		if (speed + amount <= 200) {
			speed += amount;
			
		}
		else {
			speed = 200;
		}
		distanceTravelled += speed;
		
	}
	
	public void brake(int amount) {
		if (speed > amount) {
			speed -= amount;
		}
	}
	
	public String getDetails() {
		return String.format("Car: %s  Driver: %s  Lane: %d  Speed: %d  Distance Travelled: %d\n", registrationPlate.getPlateNumber(), driverName, lane, speed, distanceTravelled);
			
	}

}
