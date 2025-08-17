
public class FDAccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FDAccount acc = new FDAccount();
		System.out.println("Current Interest Rate: ");
		acc.displayFD();
		System.out.println("-----------------------------------------");
		
		FDAccount acc1=new FDAccount(7.0f);
		System.out.println("Parameterized Interest Rate:");
		acc1.displayFD();
		System.out.println("-----------------------------------------");
		
		FDAccount.setinterestRate(7.5f);
		System.out.println("Updated interest Rate:");
		acc.displayFD();
		System.out.println("-----------------------------------------");
		
		System.out.println(acc);
		System.out.println("-----------------------------------------");
		
		System.out.println(acc1);
		System.out.println("-----------------------------------------");
		
		

	}

}
