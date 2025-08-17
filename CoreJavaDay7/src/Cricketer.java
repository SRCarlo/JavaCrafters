
public class Cricketer extends Players {
	private String team;
	private int matchPlayed;

	public Cricketer(String playername, int age, String team, int matchPlayed) {
		super(playername, age);
		this.team = team;
		this.matchPlayed = matchPlayed;
	}

	@Override
	public String toString() {
		return super.toString() + "\n\n\t\tCricketer Details.............\n\t\t\tTeam Name : " + team + "."
				+ "\n\t\t\tMatch Played : " + matchPlayed + ".";
	}

}
