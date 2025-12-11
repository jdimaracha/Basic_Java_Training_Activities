package M2_Activity6;

public class MainApplication {
	public static void main(String[] args) {
		Vehicle Car = new Car (4, "HONDA");
		Vehicle Truck = new Truck (8, "ISUZU");
		
		vehicleRefuel(Car);
		vehicleRefuel(Truck);
		
		startVehicle(Car);
		startVehicle(Truck);
		
		destroyVehicle(Car);
		destroyVehicle(Truck);

	}

	private static void vehicleRefuel(Vehicle vehicle) {
		// TODO Auto-generated method stub
		vehicle.refuel();
		
	}

	private static void startVehicle(Vehicle vehicle) {
		// TODO Auto-generated method stub
		vehicle.startEngine();
		
	}

	private static void destroyVehicle(Vehicle vehicle) {
		// TODO Auto-generated method stub
		vehicle.destroy();
	}

}
