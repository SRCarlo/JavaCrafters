
public class TV implements MediaDevice {
	private boolean isOn;

	@Override
	public void turnOn() {
		isOn = true;
		System.out.println("TV is now ON.");
	}

	@Override
	public void turnOff() {
		isOn = false;
		System.out.println("TV is now OFF.");
	}

	@Override
	public void play() {
		if (isOn) {
			System.out.println("TV is playing.");
		} else {
			System.out.println("TV is OFF. Please turn it ON to play.");
		}
	}
}
