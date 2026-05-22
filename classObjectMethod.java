package PracticeExaples;


class Library
{
	String libraryName="Vidya Books";
	
	Library()
	{
		System.out.println("Welcome to the Library!");
	}
	
	void showLocation()
	{
		System.out.println("This library is located in Mumbai");
	}
}

public class classObjectMethod {

	public static void main(String[] args) 
	{
		
		Library l = new Library();
		System.out.println(l.libraryName);
		l.showLocation();
		
	}

}
