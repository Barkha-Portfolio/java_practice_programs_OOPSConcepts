package PracticeExaples;


interface Payment
{
	void makePayment();
}

class UPI implements Payment
{
	public void makePayment()
	{
		System.out.println("UPI Payment");
	}
}

class Creditcard implements Payment
{
	public void makePayment()
	{
		System.out.println("CreditCard Payment");
	}
}

public class interfaceImplementation {

	public static void main(String[] args) 
	{
		Payment p1 = new UPI();
		p1.makePayment();
		
		
		Payment p2= new Creditcard();
		p2.makePayment();
		

	}

}
