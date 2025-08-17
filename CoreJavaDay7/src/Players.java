
public class Players {
	private String playername;
	private int age;

	public Players(String playername, int age) {
		this.playername = playername;
		this.age = age;
	}

	public String getPlayername() {
		return playername;
	}

	public void setPlayername(String playername) {
		this.playername = playername;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Player Details......... \n\tPlayer Name is : " + playername + "." + "\n\tPlayer Age is : " + age + ".";
	}

}
