package Basics;

class F 
{
	public static void main(String[] args) 
	{
		System.out.println("main starts");
		m1();
		E.m1();
		D.m1();
		System.out.println("main ends");
	}
	public static void m1()
	{
		System.out.println("m1 in F class");
	}
}
