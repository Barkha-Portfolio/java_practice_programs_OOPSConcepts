package PracticeExaples;


class Employee1
{
	private int empId;
	private String empName;
	private int salary;
	
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	
	void displaydetails()
	{
		System.out.println("Id is: "+empId+ " Name is: "+ empName+ " Salary is: "+salary);
	}
	
}

public class encapsulationGetterSetter {

	public static void main(String[] args) 
	{
		
		Employee1 e1= new Employee1();
		e1.setEmpId(321);
		e1.setEmpName("Test User");
		e1.setSalary(10000);
		
		e1.displaydetails();

	}

}
