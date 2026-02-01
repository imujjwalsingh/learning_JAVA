package multiThreading;

public class Demo03 {

	public static void main(String[] args) {
		Thread m = Thread.currentThread();
		
		m.setName("Ujjwal");
		
//		System.out.println(10/0);
		
		System.out.println(m.getName());
		System.out.println(m.getPriority());
		
	}

}
