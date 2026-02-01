package SelfPractice;

public class Test008 {
	
	public static void main(String[] args) {
		
		int[] a = {1,8,5,6,4,2,4,2,5};
		
		for(int i = 0; i<a.length; i++) {
			int next = -1;
			for(int j = i+1; j<a.length; j++) {
				if(a[j] > a[i]) {
					next=a[j];
					break;
				}
			}
			a[i] = next;
		}
		
		for(int i = 0; i<a.length; i++) System.out.println(a[i]);
		
	}

}
