package classRoomTry;

import java.util.Scanner;

public class Test6 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	      
        for(int i = 0; i<3; i++){
            String s = sc.next();
            int n = sc.nextInt();
            
            for (int j=0; j<15-s.length();j++){
                s += " ";
            }
            String num = n+"";
            while(num.length() < 3) {
                num = "0" + num;
            }
            System.out.println(s+num);
        }
	}

}
