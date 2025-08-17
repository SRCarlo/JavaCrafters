
public class Bowler extends Cricketer {
	private int wickets;
	private double runAvg;

	public Bowler(String playername, int age, String team, int matchPlayed, int wickets, double runAvg) {
		super(playername, age, team, matchPlayed);
		this.wickets = wickets;
		this.runAvg = runAvg;
	}

	@Override
	public String toString() {
		return super.toString()
				+ "\n\n\t\t\t\t\tBowler Details.................\n\t\t\t\t\t\tBowler Wickets Taken in the Cricket is : "
				+ wickets + "." + "\n\t\t\t\t\t\tBowler Give Run Average is : " + runAvg + ".";
	}

}
