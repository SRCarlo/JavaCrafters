
public class DVDPlayer implements MediaDevice {
	private boolean isOn;

	@Override
	public void turnOn() {
		isOn = true;
		System.out.println("DVD Player is now ON.");
	}

	@Override
	public void turnOff() {
		isOn = false;
		System.out.println("DVD Player is now OFF.");
	}

	@Override
	public void play() {
		if (isOn) {
			System.out.println("DVD Player is playing.");
		} else {
			System.out.println("DVD Player is OFF. Please turn it ON to play.");
		}
	}
}
