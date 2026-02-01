package SelfPractice.stringPractice;



public class sortChar {

	public static void main(String[] args) {
		
		String s = "javadev";
		
		char[] ch = s.toCharArray();

		
		//	bubble sort
		
		for(int i = 0; i < s.length()-1; i++) {
			
			for(int  j = 0; j < s.length()-1-i; j++) {
				
				if(ch[j] > ch[j+1]) {
					char temp = ch[j];
					ch[j] = ch[j+1];
					ch[j+1] = temp;
				}
				
			}
		}
		
		System.out.println(ch);

	}

}
