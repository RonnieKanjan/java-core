class TryCatch {
	public static void main(String[] args) {
		int num1 = 10;
		int num2 = args.length;
		int result;

		try{
			result = num1 / num2;

			System.out.println("Result = "+result);	
			System.out.println("This is last line of try...");
		} catch(ArithmeticException e) {
			System.out.println("Inside catch...");
			System.out.println(e);
			System.out.println("Cannot divide by zero!");
		}
		
		System.out.println("Exiting main....");
	}
}