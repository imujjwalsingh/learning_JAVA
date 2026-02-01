package Loops;

class forEach

{
	public static void main(String[] args) 
	{
		int[] a= {10, 20, 30, 40};
		
		System.out.println(a.length);
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		for (int i=0 ; i<a.length ; i++ )
		{
			System.out.println(a[i]);
		}
		System.out.println();
		
		for (int n : a)
		{
			System.out.print(n+ "\t");
		}
	}
}
