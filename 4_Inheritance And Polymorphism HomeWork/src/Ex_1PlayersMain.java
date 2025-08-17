
public class Ex_1PlayersMain {
	public static void main(String[] args) {
		Batsman batsman = new Batsman("Sachin", 47, "Batsman", 18426);
		Bowler bowler = new Bowler("Hardik Pande", 40, "Bowler", 708);
		HockeyPlayers hockeyPlayer = new HockeyPlayers("Wayne Gretzky", 62, "Forward");
		FootballPlayer footballPlayer = new FootballPlayer("Lionel Messi", 36, "Forward");
		System.out.println("BatsMan Details....");
		System.out.println(batsman);
		System.out.println("___________________________\n");
		System.out.println("Bowler Details....");
		System.out.println(bowler);
		System.out.println("___________________________\n");
		System.out.println("HockeyPlayer Details....");
		System.out.println(hockeyPlayer);
		System.out.println("___________________________\n");
		System.out.println("FootBallPlayer Details....");
		System.out.println(footballPlayer);
		System.out.println("___________________________\n");
	}
}
