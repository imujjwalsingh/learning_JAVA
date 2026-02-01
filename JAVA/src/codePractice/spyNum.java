package codePractice;

public class spyNum {

	public static void main(String[] args) {
		
		int n = 145;
		int sum = 0;
		int prod = 1;
		
		while(n>0) {
			sum += n%10;
			prod *= n%10;
			n/= 10;
		}
	
		System.out.println(sum==prod);
		

	}

}
