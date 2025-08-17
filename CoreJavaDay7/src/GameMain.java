
public class GameMain {

	public static void main(String[] args) {

		HockeyPlayer hp = new HockeyPlayer("Cyber", 18, "STE", 99);

		/* Cricketer c = new Cricketer("Joker", 17, "GodLike", 10); */

		Batsman bman = new Batsman("Naoe", 16, "Nova", 88, 999, 90.8f);

		Bowler b = new Bowler("Carlo", 20, "TapaTap", 99, 60, 50.0);
		System.out.println("...............PLAYER DETAILS...........");
		System.out.println("________________________________________________________________________________________________\n");

		System.out.println(hp);
		System.out.println("________________________________________________________________________________________________\n");
		
		/*
		 * System.out.println(c); System.out.println(
		 * "________________________________________________________________________________________________\n"
		 * );
		 */
		System.out.println(bman);
		System.out.println("________________________________________________________________________________________________\n");
		
		System.out.println(b);
		System.out.println("________________________________________________________________________________________________\n");
	}

}
