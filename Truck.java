package M2_Activity6;

public class Truck extends Vehicle {

	public Truck (int numberOfWheels, String brand) {
		super(numberOfWheels, brand);
		// TODO Auto-generated constructor stub
	}

	public void startEngine() {
		// TODO Auto-generated method stub
		System.out.println(getBrand() + " truck also started.");
	}

	@Override
	public void refuel() {
		// TODO Auto-generated method stub
		System.out.println("The truck with " + getBrand() + " brand and with " + getnumberOfWheels() + " wheels is now refueling." );
		
	}


}
