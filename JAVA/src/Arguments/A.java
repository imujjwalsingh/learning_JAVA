package Arguments;

class A 
{
	public static void main(String[] args) 
	{
		int a = 10;
		m1(a);
		System.out.println(a);
	}
	
	static void m1(int a)
	{
		System.out.println(a);
		a *= 3;
		System.out.println(a);
	}
}
