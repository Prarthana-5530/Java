class AddSub
{
	int num1;
	int num2;
	AddSub(int num1,int num2)
	{
		this.num1 = num1;
		this.num2 = num2;
	}
	int calAdd()
	{
		return num1 + num2;
	}
	int calSub()
	{
		return num1 - num2;
	}
}
class MulDiv extends AddSub
{
	MulDiv(int num1, int num2)
	{
		super(num1,num2);
	}
	int calMul()
	{
		return num1 * num2;
	}
	double calDiv()
	{
		return(double) num1 / num2;
	}
	public static void main(String args[])
	{
		MulDiv operations = new MulDiv(20,5);
		System.out.println("------Mathamatical operations--------");
		System.out.println("Numbers used: " +operations.num1 + " and " + operations.num2);
		System.out.println("Addition: " +operations.calAdd());
		System.out.println("Subtraction: " +operations.calSub());
		System.out.println("Multiplication: " +operations.calMul());
		System.out.println("Division: " +operations.calDiv());
	}
}