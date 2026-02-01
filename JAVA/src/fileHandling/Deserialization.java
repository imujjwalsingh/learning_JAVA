package fileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		FileInputStream f = new FileInputStream("C:\\Users\\ujjaw\\Desktop\\E.txt");
		
		ObjectInputStream of = new ObjectInputStream(f);
		
		Student s = (Student) of.readObject();
		System.out.println(s);
		of.close();
		System.out.println("Deserialization done");

	}

	
}
