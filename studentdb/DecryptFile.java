package studentdb;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.FileInputStream;


public class DecryptFile {
	public void decrypt() {
		try {
			final String filePath = "./studentdb/students.txt";
			final int offset = 4;

			FileInputStream fis = new FileInputStream(filePath);
			BufferedReader br = new BufferedReader(new InputStreamReader(fis));

			String read = null;
			String line = "";
 			
			while((read = br.readLine()) != null) {
				line += read + "\n";
			}

			String decrypted = "";
			for (int i = 0; i < line.length(); i++) {
			    char c = line.charAt(i);
			    if(c == '\n')
			    	decrypted += '\n';
			    else
			 	   decrypted += (char)(c - offset);
			}

		    FileOutputStream fout = new FileOutputStream(filePath);
			PrintWriter pw = new PrintWriter(fout, true);

			pw.print(decrypted);

			pw.close();

		} catch(FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}