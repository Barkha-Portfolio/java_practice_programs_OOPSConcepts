package PracticeExaples;

class School
{
	String Name="Divine Cub kids";
	
	School()
	{
		System.out.println("School Name is: "+Name);
	}
	
	void locationOfSchool()
	{
		System.out.println("This School is based out of Kolkata");
	}
}

public class classAndConstrutorAndMethod {

	public static void main(String[] args) 
	{
		School sc= new School();
		sc.locationOfSchool();

	}

}
