package M2_Activity6;

public class Car extends Vehicle {
	
	
	public Car(int numberOfWheels, String brand) {
		super(numberOfWheels, brand);
		// TODO Auto-generated constructor stub
	}

	public void startEngine() {
		// TODO Auto-generated method stub
		System.out.println(getBrand() + " car engine has been started.");
	}
	
	@Override
	public void refuel() {
		// TODO Auto-generated method stub
		System.out.println("The car with " + getBrand() + " brand and with " + getnumberOfWheels() + " wheels is now refueling." );
		
	}
	

}
