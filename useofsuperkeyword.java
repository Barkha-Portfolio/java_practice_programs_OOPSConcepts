package PracticeExaples;

class Person
{
	Person()
	{
		System.out.println("Person Created");
	}
}


class Student extends Person
{
	Student()
	{
		super();		
		System.out.println("Student Created");
	}
	
}

public class useofsuperkeyword {

	public static void main(String[] args) 
	{
		
		Student st = new Student();
		

	}

}
