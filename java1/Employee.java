class Emp
{
	int age;
	String name;
	float salary;
}
class Employee
{
	public static void main(String args[])
	{
		Emp e = new Emp();
		e.age=20;
		e.name="abc";
		e.salary=15000;
		System.out.println("Name is "+e.name);
		System.out.println("Age is "+e.age);
		System.out.println("Salary is "+e.salary);
	}
}