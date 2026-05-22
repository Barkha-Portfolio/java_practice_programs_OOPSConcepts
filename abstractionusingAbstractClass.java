package PracticeExaples;

abstract class Animal
{
	abstract void sound();
}


class cat extends  Animal
{
	void sound()
	{
		System.out.println("Meow");
	}
}

class dog extends  Animal
{
	void sound()
	{
		System.out.println("Bark");
	}
}

public class abstractionusingAbstractClass {

	public static void main(String[] args) 
	{
		
		cat c = new cat();
		c.sound();
		
		dog d= new dog();
		d.sound();
		
	}

}
