import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class client1 {
	public static void main(String[] args) {
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();

		Product p1 = new Product(101, "Engine Oil", 5000, "Castrol", new Date());
		Product p2 = new Product(102, "Air Filter", 2000, "Bosch", new Date());
		Product p3 = new Product(103, "Hydraulic Filter", 3000, "Bosch", new Date());
		Product p4 = new Product(104, "Coolant", 1500, "Valvoline", new Date());

		s.save(p1);
		s.save(p2);
		s.save(p3);
		s.save(p4);

		tr.commit();
		s.close();
		sf.close();

	}
}
