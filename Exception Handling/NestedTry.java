class NestedTry {
	public static void main(String[] args) {
		int num1 = 10;
		int num2 = args.length;
		int result;
		System.out.println("Going inside outer try...");

		try {
			System.out.println("Trying to divide...");

			result = num1 / num2;

			System.out.println("Going to inner try as result = " + result);
			 try {
			 	if(num2 == 1) {
			 		int timepass = num2 / (num2 - num2);
			 		System.out.println("Timepass = " + timepass);
			 	} else if (num2 == 2) {
			 		int arr[] = {10, 20, 30};
			 		arr[1098] = 1100;
			 	}
			 	System.out.println("Last line of inner try...");
			 } catch(ArrayIndexOutOfBoundsException e) {
			 	System.out.println("Array index out of range...");
			 }
			 System.out.println("Last line of outer try...");
		} catch(ArithmeticException e) {
			System.out.println("Outer try ke catch me divide by zero hua");
		}

		System.out.println("Exiting main....");
	}
}