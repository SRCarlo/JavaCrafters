import org.hibernate.Session;
import org.hibernate.Transaction;

public class Client3 {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        int code = 101;
        double discountPercentage = 10.0;

        Product product = (Product) session.get(Product.class, code);
        if (product != null) {
            double oldPrice = product.getPrice();
            double newPrice = oldPrice - (oldPrice * discountPercentage / 100);
            product.setPrice(newPrice);
            session.update(product);
            System.out.println("Updated Product: " + product);
        } else {
            System.out.println("Product not found with code: " + code);
        }

        transaction.commit();
        session.close();
    }
}
