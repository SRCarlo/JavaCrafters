
public class FootballPlayer extends Ex_1Players {
	private String position;

	public FootballPlayer(String name, int age, String position) {
		super(name, age);
		this.position = position;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	@Override
	public String toString() {
		return "FootballPlayer" + "Name is : " + getName() + "\nAge is : " + getAge() + "\nPosition is : " + position
				+ ".";
	}
}
