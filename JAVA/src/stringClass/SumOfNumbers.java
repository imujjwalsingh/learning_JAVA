package stringClass;

public class SumOfNumbers {

	public static void main(String[] args) {
	
		String s = "Ujjwal@6969";
		int sum = 0;
		
		for (int i = 0; i< s.length(); i++) {
			if(s.charAt(i)>='0' && s.charAt(i)<='9') 
				sum += Integer.parseInt(s.charAt(i) + "");
		}
		
		System.out.println("sum is " + sum);
	}

}
