import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileReadUsingCharacterStream {
	public static void main(String[] args) {
		FileInputStream fis = null;

		try {
			fis = new FileInputStream("data.rk");
			BufferedReader bfis = new BufferedReader(new InputStreamReader(fis));

			String line = null;

			while((line = bfis.readLine()) != null) 
				System.out.println(line);
			bfis.close();
		} catch(FileNotFoundException e) {
			e.printStackTrace ();
		} catch(IOException e) {
			e.printStackTrace();
		} finally {
			try {
				if(fis != null)
					fis.close();
			} catch(IOException e) {
				e.printStackTrace();
			}
		}
	}
}