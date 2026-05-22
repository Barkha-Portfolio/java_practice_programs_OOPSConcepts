package PracticeExaples;

class Mall
{
	Mall()
	{
		System.out.println("Welcome to the Mall");
	}
	
	Mall(String s)
	{
		this();
		System.out.println("Welcome to the "+s+ " Mall");
	}
}


public class constructorChaining {

	public static void main(String[] args) 
	{
		
		Mall m = new Mall("Oberoi");
		

	}

}
