package PracticeExaples;

class Account
{
	private String accountHolderName;
	private int balance;
	
	
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	
	public int getBalance() {
		

		if(balance < 0)
		{
			System.out.println("Account has negative balance");
		}
		else
		{
			System.out.println("Account has: "+ balance);
		}
		
		return balance;
		
	}
	public void setBalance(int balance) {
		this.balance = balance;		
	}
	
	
	void display()
	{
		System.out.println("Name:" +accountHolderName+ " Balance: "+balance);
	}
	
	
}

public class encapsulationValidationLogic {

	public static void main(String[] args) 
	{
		
		Account aa= new Account();
		aa.setAccountHolderName("Test User");
		aa.setBalance(5000);
		
		aa.display();
		
		aa.setBalance(-500);
		aa.getBalance();
		

	}

}
