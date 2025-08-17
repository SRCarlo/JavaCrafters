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
		Employee e1 = new Employee(101, "Tom Cruse", 1209070);
		PerEmployee e2 = new PerEmployee(102, "Ninja", 3559078, "Player", "Gaming");
		TempEmployee e3 = new TempEmployee(103, "Apex", 88588975, 190, "Mukesh Ambani");
		s.save(e1);
		s.save(e2);
		s.save(e3);
		t.commit();
		s.close();
		sf.close();

	}

}
