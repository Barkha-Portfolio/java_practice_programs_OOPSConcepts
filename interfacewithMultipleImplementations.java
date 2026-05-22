package PracticeExaples;

interface Transport
{
	void  booking();
}

class Bus implements Transport
{
	public void  booking()
	{
		System.out.println("This is Bus Transportation");
	}
}

class Flight implements Transport
{
	public void  booking()
	{
		System.out.println("This is Flight Transportation");
	}
}

public class interfacewithMultipleImplementations {

	public static void main(String[] args) 
	{
		Transport t;
		
		t= new Bus();
		t.booking();
		
		t= new Flight();
		t.booking();

	}

}
