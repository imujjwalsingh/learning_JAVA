package stringClass.replace;

public class MinOccuredChar {

	public static void main(String[] args) {
		
		String s = "jjjjavvvadddev";
		String temp = "";
		char minOccured = ' ';
		int count = s.length();
		
		while(s.length()>0) {
			
			char ch = s.charAt(0);
			temp = s.replace(ch+"", "");
			
			int tempCount = s.length()-temp.length();
			
			if(tempCount<count) {
				count = tempCount;
				minOccured = ch;
			}
			s = temp;
		}
		
		System.out.println(minOccured + " = " + count);
	}

}
