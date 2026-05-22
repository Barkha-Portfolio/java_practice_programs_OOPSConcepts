package PracticeExaples;


class Hospital
{
	void emergencyService()
	{
		System.out.println("Parent class");
	}
}

class CityHospital extends Hospital
{
	
	void emergencyService()
	{
		super.emergencyService();
		System.out.println("Child class");
	}
}

public class methodOverridingwithsuper {

	public static void main(String[] args) 
	{
		
		CityHospital ct= new CityHospital();
		ct.emergencyService();

	}

}
