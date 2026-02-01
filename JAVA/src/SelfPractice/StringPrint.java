package SelfPractice;

public class StringPrint {

	public static void main(String[] args) {
		
		
		String s = "abcdefghijklmnopqrstuvwxyz";
		
		for(int i = 0; i<s.length(); i++) {
			
			System.out.print(s.charAt(i));
			
			if(i%2 != 0) System.out.println();
			
		}

	}

}
