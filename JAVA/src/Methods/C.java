package Methods;

class C 
{
	public static void main(String[] args) 
	{
		System.out.println("main starts");
		
		int a = m1();
		System.out.println(a);
		
		int b = m1()*2;
		System.out.println(b);
		
		System.out.println(m1());
		System.out.println("main ends");
	}
	
	static int m1()
	{
		System.out.println("executing m1");
		
		return 10;
	}
}
