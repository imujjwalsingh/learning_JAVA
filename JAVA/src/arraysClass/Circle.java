package arraysClass;

// Demo03

public class Circle implements Comparable{
	
	int radius;
	public Circle(int r) {
		radius = r;
	}
	
	@Override
	public int compareTo(Object arg) {
		
		return radius - ((Circle)arg).radius;
		
	}
	
	@Override
	public String toString() {
		return "Circle[radius =" + radius + "]";
	
	}

}
