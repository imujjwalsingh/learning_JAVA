package SelfPractice.stringPractice;

public class removeExtraSpace {

	public static void main(String[] args) {
		
		String s = "  java   is       easy";
		
		s = s.trim();
		
		String res = "";
		
		for(int i = 0 ; i < s.length(); i++) {
			
			if(s.charAt(i) != ' ') res += s.charAt(i);
			
			else if(s.charAt(i+1) != ' ') res+= ' '; 
			
		}
		
		System.out.println(res);

	}

}
