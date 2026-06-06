class Student
{
	String name;
	int age;
	char gender;
	public Student(String name)
	{
		this.name = name;
		this.age = 0;
		this.gender = 'N';
	}
	public Student(String name, int age)
	{
		this.name = name;
		this.age = age;
		this.gender = 'N';
	}
	public Student(String name, int age, char gender)
	{
		this.name = name;
		this.age = age;
		this.gender = gender;
	}
	public void display()
	{
		//System.out.println("Student Information:-\n");
		System.out.println("\nName:"+this.name);
		System.out.println("Age:"+this.age);
		System.out.println("Gender:"+this.gender);
	}
	public static void main(String args[])
	{
		System.out.println("Student Information:-");
		Student student1 = new Student("Alice");
		Student student2 = new Student("Bob",20);
		Student student3 = new Student("Charlie",22,'M');
		student1.display();
		student2.display();
		student3.display();
	}
}