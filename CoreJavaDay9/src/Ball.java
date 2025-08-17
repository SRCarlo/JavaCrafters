
public class Ball implements Bouncable, Movable {

	@Override
	public void bounce() {
		System.out.println("Ball is Bouncable.");
	}

	@Override
	public void move() {
		System.out.println("Ball is Movelable.");
	}

}
