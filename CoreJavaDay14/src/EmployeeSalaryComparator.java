
import java.util.Comparator;

public class EmployeeSalaryComparator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		Double salary1 = o1.getSalary();
		Double salary2 = o2.getSalary();

		if (salary1 == null && salary2 == null)
			return 0;
		else if (salary1 == null)
			return 1;
		else if (salary2 == null)
			return -1;

		return salary2.compareTo(salary1);
	}
}
