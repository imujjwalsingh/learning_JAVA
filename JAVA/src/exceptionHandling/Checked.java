package exceptionHandling;

//import java.io.FileInputStream;

class LowBalanceException extends Exception{
	
	public String toString() {
		return "Balance should not be less than 5000";
	}
}

public class Checked {
	
	static void fun1() 
	{
		try {
			throw new LowBalanceException();
		}
		catch(LowBalanceException e){
			System.out.println(e);
		}
//		FileInputStream f1 = new FileInputStream("My.txt");
		
	}
	static void fun2() {
		fun1();
	}
	static void fun3() {
		fun2();
	}

	public static void main(String[] args) {
		
		fun3();

	}

}
