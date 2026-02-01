package multiThreading;

class MyThread1 extends Thread {
	public void run() {
		for(int i = 0; i<=5; i++)
			System.out.println("thread 1 :" + i);
	}
}

class MyThread2	 extends Thread{
	public void run() {
		for(int i = 0; i<= 5; i++)
			System.out.println("thread 2 :" + i);
	}
}

public class Demo02 {

	public static void main(String[] args) {
		
		MyThread1 t1 = new MyThread1();
		MyThread2 t2 = new MyThread2();
		
		t2.setPriority(10);
		
		t1.start();
		t2.start();

	}

}
