package fileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Demo02 {

	public static void main(String[] args) throws IOException  {
		
		File file = new File("C:\\Users\\ujjaw\\Desktop\\C.txt");
		FileWriter f = new FileWriter(file);
		
		if(file.canWrite()) {
			f.write("Ujjwal \n");
			f.write("Prashant \n");
			f.write("Arnab \n");
		}
		
		f.close();

	}

}
