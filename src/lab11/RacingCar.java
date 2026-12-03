package lab11;

public class RacingCar extends Car {
	private String driver;
	private double turboFactor;
	
	public RacingCar(String driver, double turboFactor, String model, double speed) {
		super(model, speed);
		this.driver = driver;
		this.turboFactor = turboFactor;
	}
	
	public String getDriver() {
		return driver;
	}
	
	public double getTurboFactor() {
		return turboFactor;
	}
	
	public void setDriver(String driver) {
		this.driver = driver;
	}
	
	public void setTurboFactor(double turboFactor) {
		this.turboFactor = turboFactor;
	}
	
	@Override
	public void accelerate(int seconds) {
		super.accelerate(seconds);
		setSpeed(getSpeed() * turboFactor);
	}

}
