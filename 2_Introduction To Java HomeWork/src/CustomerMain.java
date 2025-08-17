
public class CustomerMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer cust1 = new Customer();
		cust1.DisplayPrint();
		System.out.println("-------------------------");
		
		Customer cust2 = new Customer(2,"Ninja","Mumbai");
		cust2.DisplayPrint();
		System.out.println("-----------------------------");
		
		cust2.setcustomerId(3);
		cust2.setcustName("Joker");
		cust2.setcity("hydrabad");
		cust2.DisplayPrint();
		System.out.println("----------------------");

	}

}
