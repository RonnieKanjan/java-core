package studentdb;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class DisplayStudentData {
	public void displayData() {
		FileInputStream fis = null;
		InputStreamReader isr = null;
		BufferedReader bfis = null;	
		DecryptFile dec = new DecryptFile();
		dec.decrypt();

		try {
			fis = new FileInputStream("./studentdb/students.txt");
			isr = new InputStreamReader(fis);
			bfis = new BufferedReader(isr);

			String line = null;
			boolean flag = false;

			while((line = bfis.readLine()) != null) {
				flag = true; 
				System.out.println(line);
			} 

			if(!flag) 
				System.out.println("No students found in database");

			bfis.close();

			EncryptFile enc = new EncryptFile();
			enc.encrypt();
		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch(IOException e) {
			e.printStackTrace();
		} // finally {
		// 	try {
		// 		if(fis != null) 
		// 			fis.close();

		// 		if(bfis != null)
		// 			bfis.close();
		// 	} catch(IOException e) {
		// 		e.printStackTrace();
		// 	}
		// }
	}
}