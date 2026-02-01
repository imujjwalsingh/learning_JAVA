package fileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo05 {

	public static void main(String[] args) throws IOException {
		
		File file = new File("C:\\Users\\ujjaw\\eclipse-workspace\\JAVA\\src\\Patterns\\diamond.java");
		
		FileInputStream f = new FileInputStream(file);
		
		FileOutputStream f1 = new FileOutputStream("C:\\Users\\ujjaw\\Desktop\\B.txt");
		
		if(file.canRead()) {
			
			int n = f.read();
			
			while(n != -1) {
				f1.write(n);
				n = f.read();
			}
		}
		f.close();
		f1.close();

	}

}
