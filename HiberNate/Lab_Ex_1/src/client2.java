import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class client2 {
	public static void main(String[] args) {

		getProduct(101);
		getProduct(105);
	}

	public static void getProduct(int code) {

		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();

		Product product = (Product) s.get(Product.class, code);

		if (product != null) {
			System.out.println("Product Details: " + "Code: " + product.getCode() + ", Name: " + product.getName()
					+ ", Price: " + product.getPrice() + ", Brand: " + product.getBrand() + ", Manufacture Date: "
					+ product.getManufacturingDate());
		} else {
			System.out.println("Product not found for code: " + code);
		}

		s.close();
		sf.close();
	}
}
