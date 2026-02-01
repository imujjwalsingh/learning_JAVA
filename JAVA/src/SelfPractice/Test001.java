package SelfPractice;

public class Test001 {

	public static void main(String[] args) {
		
		String s = "Ujjwal";
		char[] arr = s.toCharArray();
		
		int i = 0;
		int j = arr.length - 1;
		System.out.println(j);
		
		while(i<j) {
			char temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}

		System.out.println(arr);
	}

}
