
public class SalesPersonMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WageEmployee wageEmployee = new WageEmployee("Cyberster", 201, 40, 18.7f);
		SalesPerson salesPerson = new SalesPerson("Naoe", 202, 30, 20.0f, 100, 2.5f);

		System.out.println(wageEmployee);
		System.out.println("_____________________________\n");
		System.out.println(salesPerson);
	}
}
