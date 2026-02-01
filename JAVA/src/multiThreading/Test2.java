package multiThreading;

class T1 extends Thread{
	
	public void run() {
		
		try {
			Test2.t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		for(int i= 0; i<=5; i++)
			System.out.println("thread1 : " +i);
	}
}

class T2 extends Thread{
	
	public void run() {
		
		for(int i = 0; i<=5; i++)
			System.out.println("thread2 : " + i);
	}
}

public class Test2 {
	static T2 t2;

	public static void main(String[] args) throws InterruptedException {
		
		T1 t1 = new T1();
		t2 = new T2();
		
		t1.start();
		
		t2.start();
		
		t1.join();
		

		for(int i = 0; i<=5; i++)
			System.out.println("main : " +i);
	}

}
