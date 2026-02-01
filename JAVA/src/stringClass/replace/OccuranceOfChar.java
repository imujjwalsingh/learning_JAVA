package stringClass.replace;

public class OccuranceOfChar {

	public static void main(String[] args) {
		
		String s = "javadeveloper";
		String temp = "";
		
		while(s.length()>0) {
			
			char ch = s.charAt(0);
			
			temp = s.replace(ch+"", "");
			
			System.out.println(ch +" = " + (s.length()-temp.length()));
			
			s= temp;	
		}
	}

}
