
class SimplePhone extends MobilePhone {
	@Override
	public void makeCall(String phoneNumber) {
		System.out.println("Audio calling " + phoneNumber + " from SimplePhone...");
	}
}
