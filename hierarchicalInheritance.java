package PracticeExaples;

class Course
{
	void courseInfo()
	{
		System.out.println("Parent class CourseInfo");
	}
}

class science extends Course
{
	void scienceinfo()
	{
		System.out.println("Scienceinfo");
		
	}
}

class commerse extends Course
{
	void commerseinfo()
	{
		System.out.println("commerseinfo");
		
	}
}

class Arts extends Course
{
	void Artsinfo()
	{
		System.out.println("Artsinfo");
		
	}
}


public class hierarchicalInheritance {

	public static void main(String[] args) 
	{
		science s1 = new science();
		s1.courseInfo();
		s1.scienceinfo();
		
		commerse c1 = new commerse();
		c1.courseInfo();
		c1.commerseinfo();
		
		Arts a1 = new Arts();
		a1.courseInfo();
		a1.Artsinfo();
		
	}

}







