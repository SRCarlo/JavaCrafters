/*CREATE OR REPLACE PROCEDURE sp_product (
    pid IN NUMBER,
    pname IN VARCHAR2,
    price OUT NUMBER
) 
AS
    new_price NUMBER;
BEGIN
    SELECT price INTO new_price 
    FROM product 
    WHERE product_id = pid;

    new_price := new_price * 2;

    UPDATE product 
    SET price = new_price 
    WHERE product_id = pid;

    price := new_price;

    COMMIT;
END;
/
*/
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class JDBCDemo8 {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Scanner sc = new Scanner(System.in);

			String sql = "{CALL sp_product(?, ?, ?)}";
			CallableStatement stmt = conn.prepareCall(sql);

			System.out.print("Enter the product ID: ");
			int productId = sc.nextInt();
			sc.nextLine();

			System.out.print("Enter the product name: ");
			String productName = sc.nextLine();

			stmt.setInt(1, productId);
			stmt.setString(2, productName);
			stmt.registerOutParameter(3, Types.INTEGER);

			stmt.execute();

			int updatedPrice = stmt.getInt(3);
			System.out.println("Updated Price: " + updatedPrice);
			sc.close();
			stmt.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
