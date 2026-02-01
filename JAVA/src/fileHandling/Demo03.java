package fileHandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class Demo03 {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream f = new FileOutputStream("C:\\Users\\ujjaw\\Desktop\\B.txt"); 
		
		String s = "Ujjwal";
		
		byte[] b = s.getBytes();
		f.write(b);
		f.close();
	}

}
