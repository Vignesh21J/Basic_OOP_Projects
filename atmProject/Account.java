package atmProject;

public class Account {
	private String accHolderName;  // r
	private int password;    // r, m
	private long accNumber;    // r
	private double balance;    // r, m

	Account() {
		
	}
	
	Account(String accHolderName, int password, long accNumber, double balance) {
		this.accHolderName = accHolderName;
		this.password = password;
		this.accNumber = accNumber;
		this.balance = balance;
	}
	
	static {
		System.out.println("Welcome to yOUR bAnK, chrompet");
	}
	
	public String getAccHolderName() {
		return accHolderName;
	}
	
	public int getPassword() {
		return password;
	}
	
	public void setPassword(int password) {
		this.password = password; 
	}
	
	public long getAccNumber() {
		return accNumber;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
	public void deposit(double amount) {
		balance = balance + amount;
	}
	
	public void withdraw(double amount) {
		balance = balance - amount;
	}
}
