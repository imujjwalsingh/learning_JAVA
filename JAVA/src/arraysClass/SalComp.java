package arraysClass;
import java.util.Comparator;

// Demo05

public class SalComp implements Comparator {
	
	public int compare(Object arg1, Object arg2) {
		Emp e1 = (Emp)arg1;
		Emp e2 = (Emp)arg2;
		
		if(e1.sal > e2.sal) return 1;
		if(e1.sal < e2.sal) return -1;
		return 0;
	}
	
}
