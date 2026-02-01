package multiThreading;

class A{
	public synchronized void m1(String s) {
		for(int i = 1; i<=5; i++) {
			System.out.println("m1 executed :" + s);
		}
	}
}

class MyThread11 extends Thread{
	A a;
	String s;
	public MyThread11(A a, String s) {
		this.a = a;
		this.s = s;
	}
	
	public void run() {
		a.m1(s);
	}
	
	
}

public class Demo05 {

	public static void main(String[] args) {
		
		A a = new A();
		
		MyThread11 t1 = new MyThread11(a, "T1");
		MyThread11 t2 = new MyThread11(a, "T2");
		
		t2.start();
		t1.start();
		
	}

}
