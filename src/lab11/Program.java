package lab11;

public class Program {

	public static void main(String[] args) {
		Car[] cars = {
				new RacingCar("Lewis", 1.25, "Ferrari", 0),
				new Car("Ford", 0),
				new RacingCar("Lando", 1.15, "McLaren", 0)
		};
		
		processCars(cars);
	

	}
	
	public static void processCars(Car[] cars) {
		for (Car car : cars) {
			car.getToSixty();
			car.accelerate(2);
			System.out.printf("Model: %s  Speed: %.2f", car.getModel(), car.getSpeed());
			if (car instanceof RacingCar) {
				RacingCar racingCar = (RacingCar) car;
				System.out.printf("  Driver: %s\n", racingCar.getDriver());
			}
			else {
				System.out.println();
			}
		}
	}

}
