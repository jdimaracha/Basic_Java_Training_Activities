package M2_Activity3;

public class Car {
	private String maker;
	private String model;
	private String color;
	private int year;


	public Car (String maker, String model, String color, int year) {
		this.maker = maker;
		this.model = model;
		this.color = color;
		this.year = year;
	
	}
	
	public void setMaker() {
		this.maker = maker;
	}
	public String getMaker() {
		return this.maker;
	}
	
	public void setModel() {
		this.model = model;
	}
	public String getModel() {
		return this.model;
	}
	
	public void setColor() {
		this.color = color;
	}
	public String getColor() {
		return this.color;
	}
	
	public void setYear() {
		this.year = year;
	}
	public int getYear() {
		return this.year;
	}
	
	public void CarInfo() {
		System.out.println("=== CAR DETAILS ===");
		System.out.println("Maker:  " + this.maker);
		System.out.println("Model:  " + this.model);
		System.out.println("Color:  " + this.color);
		System.out.println("Year:   " + this.year);
	}
}
