package fileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Demo04 {

	public static void main(String[] args) throws IOException {
		
		File file = new File("C:\\Users\\ujjaw\\eclipse-workspace\\JAVA\\src\\Patterns\\diamond.java");
		
		FileInputStream f = new FileInputStream(file);
		
		if(file.canWrite()) {
			
			int n = f.read();
			
			while(n != -1) {
				System.out.print((char)n);
				n = f.read();
			}
		}
		f.close();
	}

}
