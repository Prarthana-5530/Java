public class fina
{
	public static void main(String args[]){
		int[] arr = new int[2];
		try{
			arr[3] = 30/10;
		}
		catch(ArithmeticException e){
			System.out.println("Arithmatic Exception caught: Divsion by Zero is not allowed");
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Array Index Out of Bounds Exception caught : Invalid value");
		}
		catch(Exception e){
			System.out.println("General Exception caught :" + e);
		}
		finally{
			System.out.println("Finally block executed : Cleanup code here.");
		}
		System.out.println("Program contnues after handling exceptions...");
	}
}