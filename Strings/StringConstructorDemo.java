/**
 * String is an in-built class in Java
 * There are 6 overloaded constructor 
 * 1. String(): creates an empty string
 * 2. String(char charArr[]): creates a string from char array
 * 3. String(char charArr[], int startIndex, int numOfChars)
 * 4. String(String s1): copies s1 into another object
 * 5. String(byte ascii[]): uses ascii to get characters and makes a string out of it
 * 6. String(byte ascii[], int startIndex, int numOfChars)
 * Strings are Immutable
 * StringBuffers are mutable
 */

class StringConstructorDemo {
	public static void main(String[] args) {
		char ch[] = {'a', 'b', 'c'};
		byte b[] = {65, 66, 67, 68, 69};
		String s1 = new String();
		s1 = "Study Link";
		String s2 = new String(ch);
		String s3 = new String(ch, 1, 2);
		String s4 = new String(s1);
		String s5 = new String(b);
		String s6 = new String(b, 2, 2);
		System.out.println("S1: " + s1);
		System.out.println("S2: " + s2);
		System.out.println("S3: " + s3);
		System.out.println("S4: " + s4);
		System.out.println("S5: " + s5);
		System.out.println("S6: " + s6);
	}
}