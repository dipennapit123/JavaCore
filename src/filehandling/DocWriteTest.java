package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class DocWriteTest {
	/*
	 * a.FileReader:Read b.FileWriter:Write
	 */

	public static void main(String[] args) throws IOException {
		FileWriter file = new FileWriter("user.txt",true);
		file.write("id=3535 \n");
		file.write("username=kamal\n");
		file.write("password=kamal123\n");

		file.close();
		System.out.println("success");
	}

}
