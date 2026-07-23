package atmProject;

import java.util.Scanner;;

public class AccountDriver {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		
		Account a1 = new Account("Vikky", 2003, 1234567890L, 3000.00);
		
		boolean flag = true;
		
		while (flag) {
			System.out.println();
			System.out.println("******* *******");
			System.out.println();
			
			System.out.println("Enter your choice \n1.Check Balance \n2.Deposit \n3.Withdraw \n4.Change PIN \n5.Exit");
			int choice=sc.nextInt();
			
			switch(choice) {
				case 1 -> {
					// In Enhanced switch, no need of break stmt, automatically each blocks will have.
					System.out.println("Enter your 4-digit PIN Number: ");
					int password = sc.nextInt();
					
					if (password == a1.getPassword()) {
						System.out.println("Fetching the balance....");
						Thread.sleep(600);
						System.out.println("Available balance:"+ a1.getBalance()); 
					}
					else {
						System.out.println("Incorrect PIN Number");
					}
				}
				
				case 2 -> {
					System.out.println("Enter your 4-digit PIN Number: ");
					int password = sc.nextInt();
					
					if (password == a1.getPassword()) {
						System.out.println("Enter the Amount to Deposit: ");
						double amount = sc.nextDouble();
						
						System.out.println("Processing....");
						a1.deposit(amount);
						Thread.sleep(800);
						System.out.println("Successfully Deposited of Amount Rs. " + amount);
					}
					else {
						System.out.println("Incorrect PIN Number");
					}
				}
				
				case 3 -> {
					System.out.println("Enter your 4-digit PIN Number: ");
					int password = sc.nextInt();
					
					if (password == a1.getPassword()) {
						System.out.println("Enter the Amount to Withdraw: ");
						double amount = sc.nextDouble();
						
						if (amount >= a1.getBalance()) {
							System.out.println("Insufficent Balance");
						}
						else {
							System.out.println("Processing....");
							a1.withdraw(amount);
							Thread.sleep(800);
							System.out.println("Successfully Withdrawn of Amount Rs. " + amount);
						}
					}
					else {
						System.out.println("Incorrect PIN Number");
					}
				}
				
				case 4 -> {
					System.out.println("Enter your Old 4-digit PIN Number: ");
					int password = sc.nextInt();
					
					if (password == a1.getPassword()) {
						System.out.println("Enter the New 4-digit PIN Number: ");
						int pwd = sc.nextInt();
						
						System.out.println("Processing....");
						a1.setPassword(pwd);
						Thread.sleep(800);
						System.out.println("PIN changed successfully");
					}
					else {
						System.out.println("Incorrect PIN Number");
					}
				}
				
				case 5 -> {
					flag = false;
					System.out.println("Thank You for Visiting Us, Have a Nice Day!!");
				}
				
				default -> {
					System.out.println("Invalid choice");
				}
			}
		}
		
		sc.close();
	}

}
