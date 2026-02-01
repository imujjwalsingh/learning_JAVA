package SelfPractice.stringPractice;

public class OccuranceOfChar {

	public static void main(String[] args) {
		
		String s = "javadev";
//		String temp = "";
		
		while(s.length()>0) {
			
			int count = 0;
			
			char ch = s.charAt(0);
			
			String temp = s.replace(ch + "", "");
			
			System.out.println(ch + " " + (s.length()-temp.length()));
			
			s = temp;
		}

	}

}
