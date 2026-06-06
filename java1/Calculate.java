class Cal
{
	int add(int a, int b)
	{
		return a+b;
	}
	float add(float a,float b)
	{
		return a+b;
	}
	String add(String s1, String s2)
	{
		return s1+s2;
	}
}
class Calculate
{
	public static void main(String[] args)
	{
		Cal c = new Cal();
		System.out.println("Addition is "+c.add(10,20));
		System.out.println("Addition is "+c.add(10.5f,20.5f));
		System.out.println("Addition is "+c.add("abc","xyz"));
	}
}