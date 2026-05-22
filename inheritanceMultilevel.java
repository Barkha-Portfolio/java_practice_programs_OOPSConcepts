package PracticeExaples;

class Device
{
	void start()
	{
		System.out.println("Parent class Method start called");
	}
}

class mobile extends Device
{
	void calling()
	{
		System.out.println("Child class Method calling called");
	}

}

class SmartPhone extends mobile
{
	void internet()
	{
		System.out.println("grandchild class Method internet called");
	}
}

public class inheritanceMultilevel {

	public static void main(String[] args) 
	{
		
		SmartPhone sp= new SmartPhone();
		sp.start();
		sp.calling();
		sp.internet();

	}

}
