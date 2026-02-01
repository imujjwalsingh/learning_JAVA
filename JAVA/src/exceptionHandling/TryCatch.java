package exceptionHandling;

public class TryCatch {

	public static void main(String[] args) {
		
		try {
		int a = 10, b = 0;
		int c = a/b;
		System.out.println(c);
		}
		
		
		catch(ArithmeticException e)
		{
			System.out.println(e);
			System.out.println("Denominataor should not be zero, try again");
		}
		System.out.println("Bye");

	}

}
