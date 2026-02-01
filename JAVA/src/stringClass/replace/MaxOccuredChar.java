package stringClass.replace;

public class MaxOccuredChar {

	public static void main(String[] args) {
		
		String s = "javadev";
		String temp ="";
		char maxOccured = ' ';
		int count = 0;
		
		while (s.length()>0) {
			
			char ch = s.charAt(0);
			
			temp = s.replace(ch+"" , "");
			
			int tempCount = (s.length()-temp.length());
			
			if(tempCount>count) {
				count = tempCount;
				maxOccured = ch;
				
			}
			s = temp;
		}
		
		System.out.println(maxOccured + " = " + count);
	}

}
