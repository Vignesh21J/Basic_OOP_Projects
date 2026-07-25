package hasAReationship_Aggregation;

public class Mobile {
	int ram;
	int rom;
	
	private SmartWatch watch;

	Mobile() {
		
	}
	
	Mobile(int ram, int rom) {
		this.ram = ram;
		this.rom = rom;
	}
	
	public void connectWatch(SmartWatch watch) {
//		if (this.watch == null) {
//			this.watch = watch;
//			System.out.println("Watch is connected!");
//		}
//		else {
//			System.out.println("Watch is already connected with a smartphone");
//		}
		
		this.watch = watch;
		System.out.println("Watch is connected!");
	}
	
	public void watchDetails() {
		if (this.watch == null) {
			System.out.println("No Watch is Connected!!");
		}
		else {
			System.out.println("**** Watch Details ****");
			
			System.out.println("Watch Brand: " + watch.brand);
			System.out.println("Watch Color: " + watch.color);
			System.out.println("Watch Price: " + watch.price);
		}
	}
	
	public void disconnectWatch() {
		if (this.watch != null) {
			this.watch = null;
			System.out.println("Watch is Disconnected!");
		}
		else {
			System.out.println("Watch is not connected with any smartphone");
		}
	}
}
