
public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("___________________________________________________\n");
		MyDate openingDate = new MyDate(10, 02, 2024);
		
		Account acc = new Account(101, "Cyber", openingDate);
		System.out.println(acc);
		System.out.println("___________________________________________________");

	}

}
