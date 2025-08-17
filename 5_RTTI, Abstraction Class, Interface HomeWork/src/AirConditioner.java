
public class AirConditioner implements RemoteDevice {
	@Override
	public void switchOn() {
		System.out.println("Air Conditioner is now ON.");
	}

	@Override
	public void switchOff() {
		System.out.println("Air Conditioner is now OFF.");
	}
}
