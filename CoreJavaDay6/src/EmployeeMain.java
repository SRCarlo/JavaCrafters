
public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp[] = new Employee[3];

		Address adds = new Address(1, "Nova", "Ruins", 444000);
		Address adds1 = new Address(2, "Farm", "Ghatka", 441000);
		Address adds2 = new Address(3, "Pochanki", "Military Base", 444000);

		emp[0] = new Employee("Dr.", 101, 50000, adds);
		emp[1] = new Employee("Joker", 102, 60000, adds1);
		emp[2] = new Employee("Naoe", 103, 55000, adds2);

		emp[0].displayDetails();
		System.out.println("----------------------------------------------------");
		emp[1].displayDetails();
		System.out.println("----------------------------------------------------");
		emp[2].displayDetails();
		System.out.println("----------------------------------------------------");
		System.out.println(emp[0]);
		System.out.println("----------------------------------------------------");

		System.out.println(emp[1]);
		System.out.println("----------------------------------------------------");

		System.out.println(emp[2]);
		System.out.println("----------------------------------------------------");

		Employee.calculateAvgSal();

	}

}
