
public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager mg = new Manager(100, "Ninja", 100000, 99999);
		System.out.println(mg);
		mg.calculateSalary();
		System.out.println("__________________________________________________________\n");

		SalesEmp sale = new SalesEmp(101, "Joker", 10000, 0.7f);
		System.out.println(sale);
		sale.calculateSalary();
		System.out.println("__________________________________________________________\n");
		
		DailyWageEmp de=new DailyWageEmp(101, "Joker", 10000,20);
		System.out.println(de);
		de.calculateSalary();
		System.out.println("___________________________________________________________");

	}

}
