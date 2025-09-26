// import mypack.p1.p2.ImportSample;
import mypack.p1.p2.*;

public class ImportMain {
	public static void main(String[] args) {
		System.out.println("Main of ImportMain...");
		
		ImportSample obj1 = new ImportSample();
		ImportSample obj2 = new ImportSample("Hello World", 12);

		obj1.display();
		obj2.display();
	}
}