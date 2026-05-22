package PracticeExaples;

class Shape1
{
	int length=17;
	
	void square()
	{
		System.out.println("Area of square is: "+(length*length));
	}
	
	void rectangle(int b)
	{
		System.out.println("Area of rectangle is: "+(length*b));
	}
	
	void circle()
	{
		System.out.println("Area of circle is: "+(3.14*length*length));
	}
}

public class classAndMethod {

	public static void main(String[] args) 
	{
	
		Shape1 s1 = new Shape1();
		s1.square();
		s1.rectangle(23);
		s1.circle();
		
	}

}
