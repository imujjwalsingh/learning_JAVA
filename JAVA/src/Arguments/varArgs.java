package Arguments;

class  varArgs
{
	public static void main(String[] args) 
	{
		m1(4, 6, 7, 8);
		System.out.println();
		m1(4, 1);
		System.out.println();
		m1(3, 5, 9, 69, 690, 6900);
	}
	static void m1(int... a){
		System.out.println(a.length);
		for (int n : a )
		{
			System.out.print(n + "  ");
			
		}
	}
}
