package PracticeExaples;

class Shape
{
	void area()
	{
		System.out.println("Parent Class Area Method");
	}
}

class rectangle extends Shape
{
	void area()
	{
		int l=13;
		int b= 17;
		int area=l*b;
		System.out.println("Area of rectangle is: "+area);
	}
}

class circle extends Shape
{
	void area()
	{
		int r= 5;
		double area= 3.14*r*r;
		System.out.println("Area of Circle is:" +area);
	}
}

public class polymorphismDynamicBinding {

	public static void main(String[] args) 
	{
		
		Shape s;
		
		s = new rectangle();
		s.area();
		
		s = new circle();
		s.area();
		

	}

}
