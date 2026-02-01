package fileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Demo06 {

	public static void main(String[] args) throws IOException {
		
		FileWriter f = new FileWriter("C:\\Users\\ujjaw\\Desktop\\D.txt");
		
		try(BufferedWriter bf = new BufferedWriter(f)){
			
			bf.write("Ujjwal");
			bf.newLine();
			bf.write("JSpiders");
			
		}

	}

}
