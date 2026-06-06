import java.util.Scanner;
class book{
	String title;
	double price;
	
	void getBook(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter book title:");
		title = sc.nextLine();
		System.out.print("Enter book price:");
		price = sc.nextDouble();
	}
	void putBook(){
		System.out.println("\n---Book Details---");
		System.out.println("Title : "+title);
		System.out.println("Price $: "+price);
	}
}
class book_demo{
	public static void main(String args[]){
		book b = new book();
		b.getBook();
		b.putBook();
	}
}