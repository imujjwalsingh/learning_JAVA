package fileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Demo07 {

	public static void main(String[] args) throws IOException {
		
		FileReader f = new FileReader("C:\\Users\\ujjaw\\eclipse-workspace\\JAVA\\src\\Patterns\\diamond.java");
		
		try(BufferedReader bf = new BufferedReader(f)){
			
			String s = bf.readLine();
			while(s != null) {
				System.out.println(s);
				s = bf.readLine();
			}
		}
	}

}
