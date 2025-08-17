
public class CustomerMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Number Of Customer BEFORE Creating Object of Customer is : " + Customer.getCustCount() + ".");
		Customer cust1 = new Customer(101, "Naoe");
		Customer cust2 = new Customer(102, "Cyberia");
		Customer cust3 = new Customer(103, "Ninji");
		System.out.println("Number Of Customer AFTER Creating Object of Customer is : " + Customer.getCustCount() + ".");

	}

}
