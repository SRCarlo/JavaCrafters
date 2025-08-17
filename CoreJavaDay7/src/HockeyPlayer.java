
public class HockeyPlayer extends Players {
	private String teamName;
	private int goalScored;

	public HockeyPlayer(String playername, int age, String teamName, int goalScored) {
		super(playername, age);
		this.teamName = teamName;
		this.goalScored = goalScored;
	}

	@Override
	public String toString() {
		return super.toString()
		+ "\n\n\t\tHockey Details........\n\t\t\tTeam Name is : " + teamName + "."
				+ "\n\t\t\tGoal Scored is : " + goalScored + ".";
	}

}
