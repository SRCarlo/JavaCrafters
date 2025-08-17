import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmpMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();

		Employee emp = new Employee(1, "Naoe", 2009000);
		PerEmployee pemp = new PerEmployee(2, "Cyberia", 3456000, "Manager", "Design");
		TempEmployee temp = new TempEmployee(3, "Tom", 5900000, 10, "Zulzunwala"); 

		s.save(emp);
		s.save(pemp);
		s.save(temp);
		t.commit();
		sf.close();

	}

}
