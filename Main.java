package M2_Activity3;

public class Main {
	public static void main(String[] args) {
		Car car1 = new Car("Mitsubishi", "Mirage", "Black", 2017);
		System.out.println("=== CAR DETAILS ===");
		System.out.println("Maker:   " + car1.getMaker());
		System.out.println("Model:   " + car1.getModel());
		System.out.println("Color:   " + car1.getColor());
		System.out.println("Year:    " + car1.getYear());
		
		Car car2 = new Car("Mitsubishi", "Xpander", "White", 2021);
		System.out.println();
		car2.CarInfo();
	}
}
