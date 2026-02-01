package stringClass;

public class ToChar {

	public static void main(String[] args) {
		
		String s = "Ujjwal";
		char[] ch = s.toCharArray();
		
		System.out.println(ch[1]);
		System.out.println(ch[5]);
		
		for (int i = 0; i< ch.length; i++) {
			System.out.println(ch[i]);
		}
	}

}
