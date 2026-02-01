package SelfPractice.stringPractice;

public class OccuranceOfEachWord {

	public static void main(String[] args) {
		
		String s = "java is very very easy java";

		String[] str = s.split(" ");
		
		for(int i = 0; i<str.length - 1; i++) {
			
			if(str[i].equals("")) continue;
			
			int count = 1;
			
			String temp = str[i];
			
			for(int j = i+1; j <str.length; j++	) {
				
				if(temp.equals(str[j])) {
					count ++;
					
					str[j] = "";
				}
				
				
			}
			
			System.out.println(str[i] + " = " + count);
		}
	}

}
