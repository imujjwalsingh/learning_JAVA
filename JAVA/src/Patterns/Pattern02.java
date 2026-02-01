package Patterns;

public class Pattern02 {

	public static void main(String[] args) {
		
		int n=5;
		int space = n-1;
		int stars=1;
		char ch='A';
		
		for (int i=1; i<=n; i++) {
			
			for (int j=1; j<=space; j++) {
				System.out.print(" ");
			}
			for (int k=1; k<=stars; k++) {
				if(k==1||i==n||k==stars) {
					System.out.print(ch);
				}
				else System.out.print(" ");
				ch++;
			}
			
			System.out.println();
			stars +=2;
			space--;
			
			
		}

	}

}

