package stringClass.contains;

public class Panagram {

	public static void main(String[] args) {
		
		String s = "A Quick Brown Fox Jumps Over The Lazy Dog";
		
		s = s.toLowerCase();
		
		System.out.println(isPanagram(s));
				

	}
	
	public static boolean isPanagram(String s) {
		
		if(s.length()<26) return false;
		
		for (char ch = 'a'; ch<= 'z'; ch++) {
			if(!s.contains(ch+"")) return false;
		}
		
		return true;
	}
	
	

}
