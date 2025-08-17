import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Model.Address;
import com.Model.Employee;

public class EmpMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();

		Employee emp = new Employee(1, "Sam", 200000, new Address(1, "Era", "LibraryArea", "Pune"));
		Employee emp1 = new Employee(2, "Tom", 400000, new Address(1, "Golden", "UniversityArea", "Mumbai"));
		s.save(emp);
		s.save(emp1);
		t.commit();
		s.clear();
		sf.close();
	}

}
