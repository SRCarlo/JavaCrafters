import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		Employee emp1 = new Employee(1, "Tom", 9000090);
		PerEmployee emp2 = new PerEmployee(102, "John", 290879, "Singer", "Rap");
		TempEmployee emp3 = new TempEmployee(103, "Jhonny", 90364809, 356, "Konten");

		s.save(emp1);
		s.save(emp2);
		s.save(emp3);
		t.commit();
		sf.close();
		s.close();

	}

}
