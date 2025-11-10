package filehandling;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadText {
	public static void main(String[] args) throws IOException {
		FileInputStream file=new FileInputStream("morning.txt");
		int data;
		
		while((data=file.read())!=-1) {
			System.out.print((char)data);
		}
		
	}
}
