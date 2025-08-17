public class Bowler extends Cricketer {
	private int wicketsTaken;

	public Bowler(String name, int age, String role, int wicketsTaken) {
		super(name, age, role);
		this.wicketsTaken = wicketsTaken;
	}

	public int getWicketsTaken() {
		return wicketsTaken;
	}

	public void setWicketsTaken(int wicketsTaken) {
		this.wicketsTaken = wicketsTaken;
	}

	@Override
	public String toString() {
		return "Bowler" + "Name is : " + getName() + "\nAge is : " + getAge() + "\nRole is : " + getRole()
				+ "\nWicketsTaken is : " + wicketsTaken + ".";
	}
}
