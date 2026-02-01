package classRoomTry;

// Number to word

public class Test2 {

	public static void main(String[] args) {
		
		int num = 16969696;
		
		convert (num/10000000, " crore ");
		convert((num/100000)%100, " lakhs ");
		convert((num/1000)%100, " thousand ");
		convert((num/100)%10, " hundred ");
		convert(num%100, "");
		
		

	}
	
	public static void convert(int n, String s) {
		
		String[] one = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven",
				"twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
		
		String[] two = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
		
		if(n<=19) System.out.print(one[n] + "");
		
		else System.out.print(two[n/10] + " " + one[n%10] + "");
		
		if(n != 0) System.out.print(s);
	}

}
