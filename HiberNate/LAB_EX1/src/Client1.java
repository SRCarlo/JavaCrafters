import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class Client1 {
	public static void main(String[] args) {
		Session s = HibernateUtil.getSessionFactory().openSession();
		Transaction t = s.beginTransaction();

		Product product1 = new Product();
		product1.setCode(101);
		product1.setName("Laptop");
		product1.setPrice(150000.00);
		product1.setBrand("ROG");
		product1.setManufacturingDate(new Date());

		Product product2 = new Product();
		product2.setCode(102);
		product2.setName("Smartphone");
		product2.setPrice(80000.00);
		product2.setBrand("Samsung");
		product2.setManufacturingDate(new Date());

		Product product3 = new Product();
		product3.setCode(103);
		product3.setName("Monitor");
		product3.setPrice(80089.00);
		product3.setBrand("Sony");
		product3.setManufacturingDate(new Date());

		Product product4 = new Product();
		product3.setCode(104);
		product3.setName("CPU");
		product3.setPrice(800000.00);
		product3.setBrand("Apple");
		product3.setManufacturingDate(new Date());

		s.save(product1);
		s.save(product2);
		s.save(product3);
		s.save(product4);

		t.commit();
		s.close();

	}
}
