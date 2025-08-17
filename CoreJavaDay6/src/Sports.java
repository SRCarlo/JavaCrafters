
public class Sports {
	private String sportsName;
	private String gameType;
	private int players;

	public Sports(String sportsName, String gameType, int players) {
		this.sportsName = sportsName;
		this.gameType = gameType;
		this.players = players;
	}

	@Override
	public String toString() {
		return "\tSports Name is : " + sportsName + "." + "\n\tGame Type is " + gameType + "."
				+ "\n\tNumber Of Players " + players + ".";
	}

}
