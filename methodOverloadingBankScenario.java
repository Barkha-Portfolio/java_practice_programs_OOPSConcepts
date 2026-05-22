package PracticeExaples;


class LoanCalculator
{
	void calculateLoan(int amount)
	{
		System.out.println("Loan amount is: "+ amount);
	}
	
	void calculateLoan(int amount, double interestRate)
	{
		System.out.println("Loan amount is: "+ amount + "  And interest Rate is: "+interestRate);
	}
}

public class methodOverloadingBankScenario {

	public static void main(String[] args) 
	{
		LoanCalculator l = new LoanCalculator();
		l.calculateLoan(1000000);
		l.calculateLoan(35000, 8.5);

	}

}
