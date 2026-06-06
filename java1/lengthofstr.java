class lengthofstr
{
	public static void main(String args[])
	{
		String s = new String("Java Programming");
		int length = s.length();
		System.out.println(length);
		String lastFive = s.substring(length - 11);
		System.out.println(lastFive);
	}
}