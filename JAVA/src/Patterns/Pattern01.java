package Patterns;

/*
     	A
   	   B1C
  	  D234E
 	 F56789G
	HIJKLMNOP
	
 */

public class Pattern01 {

	public static void main(String[] args) {
		
		int n=5;
		int space = n-1;
		int stars=1;
		char ch='A';
		int a=1;
		
		for (int i=1; i<=n; i++) {
			
			for (int j=1; j<=space; j++) {
				System.out.print(" ");
			}
			for (int k=1; k<=stars; k++) {
				if(k==1||i==n||k==stars) {
					System.out.print(ch);
					ch++;
				}
				else {System.out.print(a);
				a++;}
				
			}
			
			System.out.println();
			stars +=2;
			space--;
			
			
		}

	}

}

