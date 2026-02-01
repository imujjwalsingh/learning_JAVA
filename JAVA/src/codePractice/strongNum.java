package codePractice;

public class strongNum {

	public static void main(String[] args) {
		
		int n=145;
		int sum = 0;
		int num = n;
		
		while(n>0) {
			int a = n%10;
			int fact = 1;
			for (int i = 1 ; i<=a ; i++) {
				fact *= i;
			}
			sum += fact;
			n/=10;
		}
		
	
		System.out.println(num==sum);

	}

}
