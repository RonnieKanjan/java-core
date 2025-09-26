import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/**
 * FileOutputStream(String filePath)
 * FileOutputStream(String filePath, boolean appendMode)
 * void write(int data) throws IOException
 * void write(byte[] data) throws IOException
 * void write(byte[] data, int offset, int length) throws IOException
 */

public class FileWriteUsingByteStream {
	public static void main(String[] args) {
		try {
			FileOutputStream fout = new FileOutputStream("output.txt", true);
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

			String line = null;

			while(!(line = br.readLine()).equalsIgnoreCase("stop")) {
				line = line + "\n";
				fout.write(line.getBytes());
			}

			System.out.println("File has been saved!");
			br.close();
			fout.close();
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}