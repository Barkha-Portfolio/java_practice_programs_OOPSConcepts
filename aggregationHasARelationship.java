package PracticeExaples;

class Engine
{
	void display()
	{
		System.out.println("Engine class");
	}
}


class Car
{
	Engine eng;
	
	Car(Engine eng)
	{
		this.eng= eng;
	}
	
	void displaycarinfo()
	{
		System.out.println("Car class");
		eng.display();
	}
}

public class aggregationHasARelationship {

	public static void main(String[] args) 
	{
		
		Engine e= new Engine();
		Car c= new Car(e);
		
		c.displaycarinfo();

	}

}
