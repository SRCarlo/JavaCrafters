
public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account acc1 = new Account();
		acc1.displayAccount();
		System.out.println("____________________________________________");
		acc1.setaccNo(001);
		acc1.setownerName("Cyber");
		acc1.setbalance(10000f);
		acc1.displayAccount();
	}

}
