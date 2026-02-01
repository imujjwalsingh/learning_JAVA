package Methods;

class A
{
	public static void main(String[] args) 
	{
		System.out.println("main starts");
		A a1=new A();
		a1.m1();
		System.out.println("main ends");
	}
	
	void m1()
	{
		System.out.println("m1");
	}
}
