package classRoomTry;

import java.util.Arrays;

public class Test7 {

	public static void main(String[] args) {
		
		char [] s = {'h','e','l','l','o'};
		
/*		int left = 0;
		int right = s.length-1;
		
		while(left<right) {
			char temp = s[left];
			s[left] = s[right];
			s[right] = temp;
			
			left++;
			right--;
		}
*/	
		System.out.println(Arrays.toString(s));
		
		char[] temp = new char[s.length];
		int a = 0;
		
		for(int i = s.length-1; i>=0; i--) {
			temp[a++] = s[i];
		}

		s = temp;
		
		System.out.println(Arrays.toString(s));
	}

}
