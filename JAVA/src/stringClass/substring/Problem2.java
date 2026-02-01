package stringClass.substring;

// 		BOSSSS --> BOS$S$

public class Problem2 {

	public static void main(String[] args) {
		
		String s = "BOSSSS";
		char[] ch = s.toCharArray();
		
		for (int i = 0; i<s.length(); i++) {
			int count = 1;
			
			for (int j = i+1; j<s.length(); j++) {
				if(ch[i] == 'S') {
				if(ch[i] == ch[j]) {
					count++;
					if(count==2) {
						ch[j] = '$';
						break;
					}
				}}
			}
		}
		System.out.println(ch);
	}

}
