import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileOutputStream;
import java.io.PrintWriter;

public class FileWriteUsingCharacterStream {
	public static void main(String[] args) {
		try {
			FileOutputStream fout = new FileOutputStream("output1.txt", true);
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			PrintWriter pw = new PrintWriter(fout, true);
			String line = null;

			while(!(line = br.readLine()).equalsIgnoreCase("stop")) {
				pw.println(line);
				// pw.flush();
			}

			System.out.println("File has been saved");
			pw.close();
			br.close();
			fout.close();
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}