package SelfPractice;

public class Test09 {

	public static void main(String[] args) {
		System.out.println("main starts");
		
		try {
			
			System.out.println(10/0);
			
		} catch (ArithmeticException e) {
			
//			throw  new ArithmeticException();4
			
			System.out.println("handled");
			
		} finally {
			
			System.out.println("finally block");
		}
		
		System.out.println("main ends");
		
	}

}
