package Methods;

class D 
{
	public static void main(String[] args) 
	{
		System.out.println("main starts");
		
		System.out.println(m1());
		
		System.out.println("main ends");
	}
	
	static int m1()
	{
		System.out.println("m1 starts");
		
		System.out.println("m1 ends");
		
		return m2();
	}
	
	static int m2()
	{
		System.out.println("m2 starts");
		System.out.println("m2 ends");
		return 25;
	}
}
