package SelfPractice;

public class Test002 {
	public static void main(String[] args) {
		
		String s = "Ram@123";
		int sum = 0;
		
		for(int i = 0; i < s.length(); i++) {
			char temp = s.charAt(i);
			
			if(temp >= '0' && temp <= '9')
				sum += Integer.parseInt(temp + "");
		}
		System.out.println(sum);
	}

}
