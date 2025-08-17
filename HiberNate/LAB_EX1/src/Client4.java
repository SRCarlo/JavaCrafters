import org.hibernate.Session;
import org.hibernate.Transaction;

public class Client4 {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        int code = 101;

        Product product = (Product) session.get(Product.class, code);
        if (product != null) {
            session.delete(product);
            System.out.println("Deleted Product: " + product);
        } else {
            System.out.println("Product not found with code: " + code);
        }

        transaction.commit();
        session.close();
    }
}