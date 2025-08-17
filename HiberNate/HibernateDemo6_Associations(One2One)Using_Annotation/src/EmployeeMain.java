import java.sql.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeMain {

	public static void main(String[] args) {
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();

		EmployeeDetail empd = new EmployeeDetail(101L, "9th Street", "Pune", "Maharashtra", "India");
		Employee emp = new Employee(101L, "Cyber", "Roy", Date.valueOf("2002-02-29"), "9192939495", empd);

		emp.setEmployeeDetail(empd);
		empd.setEmployee(emp);

		s.save(emp);
		s.save(empd);

		tr.commit();
		s.close();
	}
}
