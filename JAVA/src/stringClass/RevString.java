package stringClass;

public class RevString {
public static void main(String[] args) {
	
	String s = "Ujjwal";
	String res = "";
	
	for ( int i = s.length()-1 ; i>=0 ; i--) {
	
		System.out.print(s.charAt(i));
		res += s.charAt(i);
		
	}
	System.out.println("\n" +res);
}
}
