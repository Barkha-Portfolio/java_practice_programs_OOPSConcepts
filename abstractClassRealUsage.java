package PracticeExaples;

abstract class Employee
{
	abstract void calculateSalary();
	
	void employeeDetails()
	{
		System.out.println("Employee details is a concrete method");
	}

}

class FullTimeEmployee extends Employee
{
	public void calculateSalary()
	{
		int basicpay= 500;
		int salary= basicpay*8*30;
		System.out.println("Full time employee salary is: "+salary);
	}
}

class PartTimeEmployee extends Employee
{
	public void calculateSalary()
	{
		int basicpay= 300;
		int salary= basicpay*4*30;
		System.out.println("Part time employee salary is: "+salary);
	}
}


public class abstractClassRealUsage {

	public static void main(String[] args) 
	{
		Employee e;
		
		e = new FullTimeEmployee();
		e.calculateSalary();
		
		e = new PartTimeEmployee();
		e.calculateSalary();

	}

}
