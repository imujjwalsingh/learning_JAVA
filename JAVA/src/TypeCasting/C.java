package TypeCasting;

class C 
{
	public static void main(String[] args) 
	{
		char c = 'm';
		if (c >= 'a' && c <= 'z')
		{
			c = (char)(c-32);
			
			System.out.println(c);
		}
		
	}
}
