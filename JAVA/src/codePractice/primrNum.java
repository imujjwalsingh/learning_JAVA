package codePractice;

public class primrNum {

	public static void main(String[] args) {
		
		int n = 11;
		boolean flag = true;
		
		for (int i = 2; i<= n/2 ; i++) {
			if (n%i == 0) {
				flag = false;
			}
			}
		

		System.out.println(flag);
	}

}
