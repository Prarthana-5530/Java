class Student{
	String name;
	int age;
	char gender;
	
	Student(){
		name = "Yashvi";
		age = 19;
		gender = 'F';
	}
	Student(String n, int a, char g){
		name = n; 
		age = a;
		gender = g;
	}
	void show(){
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Gender : " + gender);
	}
}
class students{
		public static void main(String args[]){
			Student s1 = new Student();
			s1.show();
			Student s2 = new Student("Prarthana", 19 ,'F');
			s2.show();
			Student  s3 = new Student("Vishwas", 20, 'M');
			s3.show();
		}
}