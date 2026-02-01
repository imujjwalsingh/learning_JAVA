package exceptionHandling;

public class NestedCatch {
	public static void main(String[] args) {
	
		int [] a = {30,20,10, 40, 0	};
		
		try {
			int c = a[0]/a[2];
			System.out.println("result is " + c);
			
			try {
				System.out.println(a[5]);
			}
			catch(ArrayIndexOutOfBoundsException z) {
				System.out.println(z);
			}
			
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
	
	}
}
