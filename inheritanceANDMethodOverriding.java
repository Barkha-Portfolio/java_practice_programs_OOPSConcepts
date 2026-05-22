package PracticeExaples;

class Vehicle
{
	void fuelType()
	{
		System.out.println("Runs on fuel");
	}
}

class ElectricCar extends Vehicle
{
	void fuelType()
	{
		System.out.println("Runs on electricity");
	}
}



public class inheritanceANDMethodOverriding {

	public static void main(String[] args) {
		

		Vehicle v1= new Vehicle();
		v1.fuelType();
		
		ElectricCar ec1 = new ElectricCar();
		ec1.fuelType();
	}

}
