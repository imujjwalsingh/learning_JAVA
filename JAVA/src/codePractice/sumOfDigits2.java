package codePractice;

public class sumOfDigits2 {

	public static void main(String[] args) {
	
		int n = 999;
		int sum = 0;
		while(n>0) {
			sum += n%10;
			n/= 10;
			
			if (n==0) {
				if (sum>9) {
					n=sum;
					sum=0;
				}
			}
		}
		
		System.out.println(sum);

	}

}
