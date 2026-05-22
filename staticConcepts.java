package PracticeExaples;

class University
{
	static String country="India";
	String universityName;
	
	void display(String universityName)
	{
		System.out.println(universityName + " is present in "+country);
	}
}

public class staticConcepts {

	public static void main(String[] args) 
	{
		
		University u= new University();
		u.display("RIT");
		u.display("SIT");
		
		System.out.println(University.country);
	}

}
