package PracticeExaples;

class Student11
{
	static String collegeName="ABC";
	int rollNo;
	
	static void display(int rollNo)
	{
		System.out.println("College name is: "+collegeName+ " Roll Number is: "+rollNo);
	}
}

public class staticKeyword {

	public static void main(String[] args) 
	{
		Student11.display(989);
		
		Student11 s1= new Student11();
		s1.display(123);
		s1.display(456);
		
		
	}

}
