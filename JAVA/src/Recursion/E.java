package Recursion;

class E 
{
	public static void main(String[] args) 
	{
		m1(0, 2, 'a');
	}
	
	static void m1(int start, int end, char c){
		if (start>=end)
		{
			System.out.println(c);
			return;
		}
		for (int i = start ; i<=end ; i++ )
		{
			m1(start+1, end, ++c);
		}
	}
}
