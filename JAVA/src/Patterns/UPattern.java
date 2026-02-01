package Patterns;

public class UPattern {

	public static void main(String[] args) {
		
		int n=5;
		
		for (int i=1 ; i<=n ; i++) {
			
			for (int j=1; j<=n; j++) {
				
				if( j==1||j==n||i==n) System.out.print("* ");
				else System.out.print("  ");
			}
			
			System.out.println();
		}
		System.out.println();
		
		for (int i=1 ; i<=n ; i++) {
			
			for (int j=1; j<=n; j++) {
				
				if( j==3 || i==1 || (i==3 && j==1)||(i==4&&j==2)) System.out.print("* ");
				else System.out.print("  ");
			}
			
			System.out.println();
		}
		System.out.println();
		
		for (int i=1 ; i<=n ; i++) {
			
			for (int j=1; j<=n; j++) {
				
				if( j==3 || i==1 || (i==3 && j==1)||(i==4&&j==2)) System.out.print("* ");
				else System.out.print("  ");
			}
			
			System.out.println();
		}
		System.out.println();
		
		for (int i=1 ; i<=n ; i++) {
			
			for (int j=1; j<=n; j++) {
				
				if( i==n|| j==1 || j==n || (i==3&&j==3)||(i==4&&j==3)) System.out.print("* ");
				else System.out.print("  ");
			}
			
			System.out.println();
		}
		System.out.println();
		
		for (int i=1 ; i<=n ; i++) {
			
			for (int j=1; j<=n; j++) {
				
				if( j==1||j==n||i==1||i==3) System.out.print("* ");
				else System.out.print("  ");
			}
			
			System.out.println();
		}
		System.out.println();
		
		for (int i=1 ; i<=n ; i++) {
			
			for (int j=1; j<=n; j++) {
				
				if(j==1||i==n) System.out.print("* ");
				else System.out.print("  ");
			}
			
			System.out.println();
		}

	}

}
