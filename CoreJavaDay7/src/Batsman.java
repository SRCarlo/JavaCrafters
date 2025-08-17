
public class Batsman extends Cricketer {
	private int runScore;
	private float battingAvg;

	public Batsman(String playername, int age, String team, int matchPlayed, int runScore, float battingAvg) {
		super(playername, age, team, matchPlayed);
		this.runScore = runScore;
		this.battingAvg = battingAvg;
	}

	@Override
	public String toString() {
		return super.toString() + "\n\n\t\t\t\tBatsman Details............\n\t\t\t\t\tCrickete Run Score is : "
				+ runScore + "." + "\n\t\t\t\t\tBatsman Batting Average is : " + battingAvg + ".";
	}

}
