package PracticeExaples;


class Calculator
{
	int add(int a, int b)
	{
		return a+b;		
	}
	
	double add(double a, double b)
	{
		return a+b;		
	}
}

public class methodOverloading {

	public static void main(String[] args) {
		
		
		Calculator c1= new Calculator();
		
		System.out.println(c1.add(10, 27));
		System.out.println(c1.add(10.6, 45.7));

	}

}
