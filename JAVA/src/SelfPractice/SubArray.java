package SelfPractice;

// 	program to print sum of sub-arrays if the sum of elements of of sub-arrays is even
//	1+2+3 = 6 (even)

public class SubArray {
	
	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 4, 5 };

		int sum = 0;
		
		for(int i = 0; i < a.length; i++) {
			
			for(int j = i ; j<a.length; j++) {
				
				int sumTemp = 0;
				
				for(int k = i; k <= j; k++) {
					
					sumTemp += a[k];
				}
				
				if(sumTemp % 2 == 0) sum += sumTemp;
			}
			
		}
		System.out.println(sum);
	}

}
