package filehandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class CreateFile {
	/*
	 * a. FileInputStream:read file
	 * b.FileOutputStream:write file
	 */
	
	
	public static void main(String[] args) throws IOException {
		FileOutputStream file =new FileOutputStream("morning.txt");
		file.write("GoodMorning".getBytes());
		file.close();
		
		
		
	}

}
