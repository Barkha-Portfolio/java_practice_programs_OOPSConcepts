package PracticeExaples;

class Bank
{
	final long IFSC=918;
	final void IFSC()
	{
		System.out.println("IFSC is: "+IFSC);
	}
	
}


class HDFCBank extends Bank
{
//	void IFSC()
//	{
//		System.out.println("IFSC is: "+IFSC);
//	}
}

public class finalKeyword {

	public static void main(String[] args) 
	{
		
		Bank b = new Bank();
		b.IFSC();

	}

}
