package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DocFileRead {
	public static void main(String[] args) throws IOException {
		FileReader file=new FileReader("user.txt");
		BufferedReader br=new BufferedReader(file);
		
		String line;
		br.readLine();//to skip 
		while((line=br.readLine())!=null) {
			System.out.println(line);
			/*
			 * read file and store data in database
			 */
		}
	}

}
