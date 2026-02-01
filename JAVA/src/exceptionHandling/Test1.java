package exceptionHandling;

public class Test1 {
	
	static int meth2(int a , int b) {
		int c ;
		c = a/b;
		return c;
	}
	
	static void meth1() {
		int r = meth2(10,0);
		System.out.println(r);
	}

	public static void main(String[] args) {
		
		meth1();

	}

}
