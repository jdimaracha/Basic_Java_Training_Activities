package M2_Activity6;

public abstract class Vehicle implements Refuelable {
	private int numberOfWheels;
	private String brand;
		
	public Vehicle (int numberOfWheels, String brand) {
		this.numberOfWheels = numberOfWheels;
		this.brand = brand;
	}
	
	abstract void startEngine();
	
	public void setnumberOfWheels(int numberOfWheels) {
		this.numberOfWheels = numberOfWheels;
	}
	
	public int getnumberOfWheels() {
		return this.numberOfWheels;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getBrand() {
		return brand;
	}

	public void destroy() {
		System.out.println("Currently destroying " + getBrand() + " vehicle.");
	}
}
