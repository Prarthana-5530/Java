interface printable
{
	void print();
}
interface showable extends printable
{
	void show();
}
class test_multiple implements showable
{
	public void print()
	{
		System.out.println("Welcome to");
	}
	public void show()
	{
		System.out.println("Atmiya University");
	}
	public static void main(String args[])
	{
		test_multiple test = new test_multiple();
		test.print();
		test.show();
	}
}