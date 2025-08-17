import org.hibernate.Session;

public class Client2 {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        int code = 101;
        Product product = (Product) session.get(Product.class, code);
        if (product != null) {
            System.out.println("Retrieved Product: " + product);
        } else {
            System.out.println("Product not found with code: " + code);
        }

        session.close();
    }
}