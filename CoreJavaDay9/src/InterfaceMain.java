
public class InterfaceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bouncable b = new Ball();
		((Ball) b).bounce();
		Movable m = new Ball();
		((Ball) m).move();
		Movable m1 = new Car();
		m1.move();

	}

}
