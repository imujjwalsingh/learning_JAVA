package arraysClass;

import java.util.Arrays;
import java.util.Comparator;

class LengthCompare implements Comparator{
	
	public int compare(Object arg1, Object arg2) {
		
		return ((String)arg1).length() - ((String)arg2).length() ;
	}
}

public class Demo06 {

	public static void main(String[] args) {
		
		String[] a = {"javascript", "java", "python", "c"};
		
		Arrays.sort(a, new LengthCompare());
		
		for(String s : a ) System.out.println(s);

	}

}
