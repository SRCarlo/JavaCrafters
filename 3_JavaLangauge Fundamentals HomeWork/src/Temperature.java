
public class Temperature {
	private double cel, far = 0;

	public Temperature() {

	}

	public Temperature(double cel) {
		super();
		this.cel = cel;
	}

	public double Conveter() {
		far = (cel * 1.8) + 32;
		return far;

	}

}
