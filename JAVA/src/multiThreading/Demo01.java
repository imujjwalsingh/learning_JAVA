package multiThreading;

class MyThread extends Thread {

	@Override
	public void run() {
		for (int i = 0; i <= 5; i++)
			System.out.println("MyThread :" + i);

	}
}

public class Demo01 {

	public static void main(String[] args) {

		MyThread t1 = new MyThread();
		t1.start();
//		t1.start();

		for (int i = 0; i <= 5; i++)
			System.out.println("main : " + i);

	}

}
