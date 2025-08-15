abstract class Shape {
	private int side1;
	private int side2;

	Shape(int side1, int side2) {
		this.side1 = side1;
		this.side2 =side2;
	}

	int getSide1() { return side1; }
	int getSide2() { return side2; }

	abstract void area();
	abstract void perimeter();
}

class Rectangle extends Shape {
	Rectangle(int side1, int side2) {
		super(side1, side2);
	}

	void area() {
		int a = getSide1() * getSide2();
		System.out.println("Area of Rectangle: " + a);
	}

	void perimeter() {
		int p = 2 * (getSide1() + getSide2());
		System.out.println("Perimeter of Rectangle: " + p);
	}
}

class Square extends Shape {
	Square(int side) {
		super(side, side);
	}

	void area() {
		float a = getSide1() * getSide2();
		System.out.println("Area of Square: " + a);
	}

	void perimeter() {
		int p = 4 * getSide2();
		System.out.println("Perimeter of Square: " + p);

	}
}

class ShapeDemo {
	public static void main(String[] args) {
		Shape s;
		Square sq = new Square(10);
		Rectangle r = new Rectangle(10, 20);

		s = sq;
		s.area();
		s.perimeter();

		s = r;
		s.area();
		s.perimeter();
	}
}