package filehandling;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class FileTest {
	
	public static void main(String[] args) throws IOException {
		File file=new File("users/dpain/downloads/employees.csv");
		System.out.println(file.exists());
		
		File dir=new File("Users/dpain/desktop/dipen");
		dir.mkdir();
		
		
		//get all file names from folder
		String[] fileNames=dir.list();
		System.out.println(Arrays.asList(fileNames));
		
		
		//get all files from folder and read all
		File[] files=dir.listFiles();
		
		for(File f1:files) {
			Files.readString(Path.of(f1.getAbsolutePath()));
			System.out.println(Files.readString(Path.of(f1.getAbsolutePath())));
		}
		
		//delete file
		Files.delete(Path.of("e://employee.txt"));
		
		//
		
		
		
		
	}

}
