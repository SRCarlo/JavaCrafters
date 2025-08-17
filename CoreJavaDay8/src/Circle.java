
public class Circle extends MyShape {
	private float PI;
	private int radius;

	public Circle(int radius) {
		this.radius = radius;
		PI = 3.14f;
	}

	@Override
	public void area() {
		System.out.println("Area of Circle is : " + radius * PI * PI + ".");
	}

}
