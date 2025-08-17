
public class Batsman extends Cricketer {
	private int runsScored;

	public Batsman(String name, int age, String role, int runsScored) {
		super(name, age, role);
		this.runsScored = runsScored;
	}

	public int getRunsScored() {
		return runsScored;
	}

	public void setRunsScored(int runsScored) {
		this.runsScored = runsScored;
	}

	@Override
	public String toString() {
		return "Batsman" + "Name is : " + getName() + "\nAg is : " + getAge() + "\nRole is : " + getRole()
				+ "\nRunsScored is : " + runsScored + ".";
	}
}
