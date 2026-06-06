import java.util.Scanner;
class menu
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int choice;
		do{
			System.out.println("\n-----Menu-----");
			System.out.println("1. Factorial");
			System.out.println("2. Even or Odd");
			System.out.println("3.Exit");
			System.out.println("Enter your choice(1-3):");
			choice = sc.nextInt();
			
			switch(choice){
				case 1:
					System.out.println("Enter a number to find factorial:");
					int num = sc. nextInt(); 
					if(num < 0){
						System.out.println("Factorial not defined for nagetive numbers.");
					}else{
						long factorial = 1;
						for(int i=1;i<=num;i++){
							factorial*=i;
						}
						System.out.println("Factorial of " + num +" is " +factorial);
					}
					break;
				case 2:
					System.out.println("Enter a number to check even or odd:");
					int number = sc.nextInt();
					if(number % 2 == 0){
						System.out.println(number + "is Even.");
					}else{
						System.out.println(number + " is odd");
					}
					break;
				case 3:
					System.out.println("Exiting program. Thank you!");
					break;
				default:
					System.out.println("Invalid choice. Please enter 1 to 3.");
			}
		}while(choice != 3);
	}
}