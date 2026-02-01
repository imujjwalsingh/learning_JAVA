package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Demo5 {

	public static void main(String[] args) {
		
		String exp = "[0-9]";
		String s = "avasgff3478fdjk39rn";
		
		int sum = 0;
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		while(m.find()) sum += Integer.parseInt(m.group());
		
		System.out.println(sum);

	}

}
