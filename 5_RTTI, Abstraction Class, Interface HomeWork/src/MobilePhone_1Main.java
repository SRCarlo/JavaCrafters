
public class MobilePhone_1Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MobilePhone mySmartphone = new ExaSmartPhone();
		mySmartphone.makeCall("9988776655\n");
		System.out.println("______________________________________\n");

		MobilePhone mySimplePhone = new SimplePhone();
		mySimplePhone.makeCall("9092949698\n");
	}
}
