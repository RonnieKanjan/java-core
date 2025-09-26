import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * FileInputStream(String filePath) throws FileNotFoundException
 * int read() throws IOException
 * returns -1 if it encounters end of file
 * void close() throws IOException
 */

public class FileReadUsingByteStream {
	public static void main(String[] args) {
		FileInputStream fis = null;

		try {
			fis = new FileInputStream("data.rk");
			int byteData;
			while((byteData = fis.read()) != -1) 
				System.out.print((char)byteData);
		} catch(FileNotFoundException e) {
			e.printStackTrace();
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