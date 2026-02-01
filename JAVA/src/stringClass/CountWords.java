package stringClass;

public class CountWords {

	public static void main(String[] args) {

//		String s = "java is easy right";
//		int count = 0;
//		int i = 0;
//		
//		while (i<s.length()) {
//			while (i<s.length() && s.charAt(i) != ' ') i++;
//			count ++;
//			i++;
//		}
//		
//		System.out.println("words = " + count);
		
		String s = "jkk jk kjk j ";
		
		int count = 0;
		
		for (int i= 0; i<s.length(); i++) {
			
//			if(s.charAt(0) != ' ') {
//				count++;
//			}
			
			if(s.charAt(i)>='a' && s.charAt(i)<='z') {
			if(i==0  || (s.charAt(i) != ' ' && s.charAt(i-1) == ' ')) count ++;
		}}
		
		System.out.println(count + " words");
		
	}

}
