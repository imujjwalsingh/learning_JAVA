package arraysClass;

// Demo04

public class Emp implements Comparable {
	String name;
	int id;
	double sal;
	static int x = 100;
	
	public Emp(String name, double sal) {
		this.name = name;
		this.sal = sal;
		id = x++;
	}
	
	
	@Override
	public int compareTo(Object arg) {
		
		Emp e = (Emp) arg;
		
		return name.compareTo(e.name);
	}
	
	public String toString() {
		
		return name + " " + id + " " + sal;
	}
	
}
