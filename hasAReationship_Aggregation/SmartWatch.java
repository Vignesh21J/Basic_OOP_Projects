package hasAReationship_Aggregation;

public class SmartWatch {
	String brand;
	String color;
	double price;

	SmartWatch() {
		
	}
	
	SmartWatch(String brand) {
		this.brand = brand;
	}
	
	SmartWatch(String brand, String color) {
		this(brand);
		this.color = color;		
	}
	
	SmartWatch(String brand, String color, double price) {
		this(brand, color);
		this.price = price;
	}
}
