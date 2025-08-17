
public class Customer {
	private int customerId;
	private String custName;
	private String city;

	public Customer() {
		customerId = 1;
		custName = "Cyber";
		city = "Nagpur";

	}

	public Customer(int customerId, String custName, String city) {
		this.customerId = customerId;
		this.custName = custName;
		this.city = city;
	}

	public void setcustomerId(int customerId) {
		this.customerId = customerId;
	}

	public void setcustName(String custName) {
		this.custName = custName;
	}

	public void setcity(String city) {
		this.city = city;
	}
	
	public int getcustomerId() {
		return customerId;
	}
	
	public String getcustName() {
		return custName;
	}
	
	public String getcity() {
		return city;
	}
	
	public void DisplayPrint() {
		System.out.println("Customer Details..");
		System.out.println("Customer Id:"+customerId+".");
		System.out.println("Customer Name:"+custName+".");
		System.out.println("Customer City:"+city+".");
	}
}
