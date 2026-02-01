package stringClass;

public class Pallindrome {

	public static void main(String[] args) {
		
		String s = "racecar";
		String rev = "";
		String temp = s;
		
		for (int i = s.length()-1; i>=0; i--) {
			rev += s.charAt(i);
			
		}
		
		if(temp.equals(rev)) System.out.println("yes");
		else {
			System.out.println("no");
		}
	}

}
