
public class Television implements RemoteDevice {
	@Override
	public void switchOn() {
		System.out.println("Television is now ON.");
	}

	@Override
	public void switchOff() {
		System.out.println("Television is now OFF.");
	}
}
