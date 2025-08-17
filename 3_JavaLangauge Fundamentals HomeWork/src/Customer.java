
public class Customer {
	static int custCount = 0;
	private int custId;
	private String name;

	public Customer() {
		custCount++;

	}

	public Customer(int custId, String name) {
		this.custId = custId;
		this.name = name;
		custCount++;
	}

	public static int getCustCount() {
		return custCount;
	}

	public static void setCustCount(int custCount) {
		Customer.custCount = custCount;
	}

	public int getCustId() {
		return custId;
	}

	public void setCustId(int custId) {
		this.custId = custId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", name=" + name + "]";
	}

}
