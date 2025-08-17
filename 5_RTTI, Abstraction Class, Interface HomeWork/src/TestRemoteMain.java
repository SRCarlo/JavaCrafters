
public class TestRemoteMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MediaDevice myTV = new TV();
		myTV.turnOn();
		myTV.play();
		myTV.turnOff();

		System.out.println(); 

		MediaDevice myDVDPlayer = new DVDPlayer();
		myDVDPlayer.turnOn();
		myDVDPlayer.play();
		myDVDPlayer.turnOff();
	}
}
