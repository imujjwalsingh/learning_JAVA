package Recursion;

// print 1 to 19

public class F {

	public static void main(String[] args) {
		
		display(1);
	}
	
	static void display(int n) {
		
		if(n>10) return;
		
		System.out.println(n);
		
		display(n+1);
	}

}
