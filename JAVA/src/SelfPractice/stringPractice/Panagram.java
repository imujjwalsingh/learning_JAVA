package SelfPractice.stringPractice;

public class Panagram {

	public static void main(String[] args) {
		
		String s = "a quick brown fox jumps over the lazy dog";
		
		System.out.println(isPanagram(s));

	}
	
	public static boolean isPanagram(String s) {
		
		if(s.length() < 26) return false;
		
		for(char start = 'a'; start <= 'z'; start++) {
			if(!s.contains(start+"")) return false;
		}
		return true;
		
	}
	
	

}
