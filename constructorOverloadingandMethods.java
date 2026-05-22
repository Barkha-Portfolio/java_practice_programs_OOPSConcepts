package PracticeExaples;

class School1
{
	String name;
	String Address;
	String strength;
	
	School1(String name,String Address)
	{
		this.name=name;
		this.Address=Address;
		this.strength="Photgraphy";
	}
	
	School1(String name,String Address,String strength)
	{
		this.name=name;
		this.Address=Address;
		this.strength=strength;
	}
	
	
	void Display()
	{
		System.out.println("Name of School is: "+name+ "  Address of school is: "+Address+ " Strength is: "+strength);
	}
}

public class constructorOverloadingandMethods {

	public static void main(String[] args) 
	{
		
		School1 sch1= new School1("Divine Cub Kids","Kolkata");
		
		School1 sch2= new School1("Divine Cub Kids","Kolkata","AI Skills");
		
		sch1.Display();
		sch2.Display();
		
		
	}

}
