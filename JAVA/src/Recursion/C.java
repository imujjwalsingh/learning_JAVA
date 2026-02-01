package Recursion;

class C
{
	public static void main(String[] args) 
	{
		m1(1);
	}
	
	static void m1 (int i){
		System.out.print(i);
		if (i >= 3)
		{
			return;
		}
		m1(i+1);
		System.out.print(i);
		m1(i+1);
		System.out.print(i);
	}
}
