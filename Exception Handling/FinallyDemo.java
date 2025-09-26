class FinallyDemo {
	static int divide(int num1, int num2) throws ArithmeticException {
		try {
			System.out.println("Inside try of divide...");
			return num1 / num2;
		} finally {
			System.out.println("Inside finally of divide...");
		}
	}

	public static void main(String[] args) {
		int num1 = 12;
		int num2 = args.length;

		try {
			int res = divide(num1, num2);
			System.out.println("Res = " + res);
		} catch (ArithmeticException e) {
			System.out.println("Caught in main " + e);
		} finally {
			System.out.println("Inside finally of main...");
		}

		System.out.println("Exiting main...");
	}
}