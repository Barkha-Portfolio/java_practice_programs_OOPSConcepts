package PracticeExaples;

class Camera
{
	void capture()
	{
		System.out.println("Normal Camera");
	}
}

class DSLRCamera extends Camera
{
	void capture()
	{
		System.out.println("DSLR Camera");
	}
}

public class polymorphismRuntimeUpcasting {

	public static void main(String[] args) 
	{
		
		Camera c= new DSLRCamera();
		c.capture();
		
	}

}
