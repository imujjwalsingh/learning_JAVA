package codePractice;

public class perfectNum {

	public static void main(String[] args) {
		
		int n = 25;
		int sum = 0;
		
		for (int i = 1 ; i <= n/2 ; i++) {
			if (n%i == 0) sum += i;
		}
		
		if(sum == n) System.out.println("yes");
		else {
			System.out.println("no");
		}

	}

}
