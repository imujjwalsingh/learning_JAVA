package fileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization {

	public static void main(String[] args) throws IOException {
		
		Student s = new Student("Ujjwal", 23, 001);
		
		FileOutputStream f = new FileOutputStream("C:\\Users\\ujjaw\\Desktop\\E.txt");
		
		try(ObjectOutputStream o = new ObjectOutputStream(f)){
			o.writeObject(s);
		}
		
		System.out.println("Serialization done");
		
	}

}
