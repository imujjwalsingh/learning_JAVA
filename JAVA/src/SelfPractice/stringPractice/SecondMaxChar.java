package SelfPractice.stringPractice;

public class SecondMaxChar {

	public static void main(String[] args) {
		
		String s = "javadevaj";
		
		char firstMax = ' ';
		int firstIntMax = 0;
		
		char secondMax = ' ';
		int secondIntMax = 0;
		
		
		while(s.length()>0) {
			
			char temp = s.charAt(0);
			int intTemp = 0;
			
			String str = s.replace(temp+"", "");
			
			intTemp = (s.length()-str.length());
			
			if(intTemp > firstIntMax) {
				
				secondIntMax = firstIntMax;
				secondMax = firstMax;
				
				firstIntMax = intTemp;
				firstMax = temp;
			}
			else if(intTemp > secondIntMax && intTemp < firstIntMax) {
				secondIntMax = intTemp;
				secondMax = temp;
			}
			
			s = str;
			
		}
		
		System.out.println(secondMax + " = " + secondIntMax);
		
	}

}
