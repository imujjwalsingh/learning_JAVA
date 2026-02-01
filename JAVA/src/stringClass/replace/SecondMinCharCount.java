package stringClass.replace;

public class SecondMinCharCount {

	public static void main(String[] args) {

		String s = "aaaabbcccd";
		String temp = "";
		char first = ' ';
		char second = ' ';
		int firstCount = s.length();
		int secondCount = s.length();
		
		while(s.length()> 0) {
			char ch = s.charAt(0);
			temp = s.replace(ch+"", "");
			int tempCount = s.length()-temp.length();
			
			if(tempCount<firstCount	) {
				second = first;
				secondCount = firstCount;
				
				first = ch;
				firstCount = tempCount;
			}
			else if(tempCount<secondCount && tempCount>firstCount) {
				second = ch;
				secondCount = tempCount;
			}
			s = temp;
		}
		
		System.out.println(second + " = " + secondCount);
	}

}
