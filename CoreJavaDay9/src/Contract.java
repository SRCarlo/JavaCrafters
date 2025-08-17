
public class Contract implements Printable {
	private String name;
	private int time_period;

	public Contract() {
		name = "Carlo";
		time_period = 10;
	}

	@Override
	public void print() {
		System.out.println("Contract name is : " + name + "\nContract Time-period is : " + time_period + ".");

	}

}
