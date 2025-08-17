
public class RemoteDeviceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RemoteDevice tv = new Television();
		tv.switchOn();
		tv.switchOff();

		RemoteDevice ac = new AirConditioner();
		ac.switchOn();
		ac.switchOff();
	}
}
