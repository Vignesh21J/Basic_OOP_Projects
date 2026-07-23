package hasAReationship_Aggregation;

import java.util.Scanner;

// LAZY Loading

public class MobileDriver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Mobile mobile = new Mobile(6, 128);
		
		boolean flag = true;
		
		while(flag) {
			System.out.println("Enter any of the choice as (1, 2, 3, 4)");
			System.out.println("\n1. Connect the SmartWatch \n2. Show Watch Details \n3. Disconnect the SmartWatch \n4. Close/Exit");
			
			int choice = sc.nextInt();
			
			switch(choice) {
				case 1 : {
					if (mobile.watch == null) {
						System.out.println("Enter Watch brand: ");
						String brand = sc.next();
						System.out.println("Enter Watch Color: ");
						String color = sc.next();
						System.out.println("Enter Watch Price: ");
						double price = sc.nextDouble();
						
						mobile.connectWatch(new SmartWatch(brand, color, price));
					}
					else {
						System.out.println("Watch is already connected with a smartphone");
					}
				}
				break;
				
				case 2 : {
					mobile.watchDetails();
				}
				break;
				
				case 3 : {
					mobile.disconnectWatch();
				}
				break;
				
				case 4 : {
					flag = false;
				}
				break;
				
				default : {
					System.out.println("Invalid Input");
				}
			}
		}
		
		
		sc.close();
	}

}
