package stringClass.replace;

// program to print second maximum occurred character in a string

public class SecondMaxCharCount {

	public static void main(String[] args) {

		String s = "aajjjjvvvv";
		String temp = "";
		String first = "";
		String second = "";
		int firstCount = 0;	
		int secondCount = 0;
		
		while(s.length()>0) {
			
			char ch = s.charAt(0);
			temp = s.replace(ch+"" , "");
			int tempCount = s.length()- temp.length();
			
			if(tempCount>firstCount) {
				
				secondCount = firstCount;
				second = first;
				
				firstCount = tempCount;
				first = ch+"";
			}
			else if (tempCount > secondCount && tempCount<firstCount) {
                secondCount = tempCount;
                second = ch+"";
            }
			s = temp;
		}
		
		System.out.println(second + " = " + secondCount);
	}

}
