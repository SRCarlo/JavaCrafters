
public class Address {
	private int houseNo;
	private String colony;
	private String city;
	private int pinCode;

	public Address(int houseNo, String colony, String city, int pinCode) {
		this.houseNo = houseNo;
		this.colony = colony;
		this.city = city;
		this.pinCode = pinCode;
	}

	@Override
	public String toString() {
		return "Address..........\nHouse No is " + houseNo + "\nColony is " + colony + "\nCity is " + city
				+ "\nPinCode is " + pinCode + ".";
	}

}
