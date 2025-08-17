import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDemo3DML {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";

			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			// DML Execute Update Query..............

			String sql = "Insert into Books (Book_id,Book_name,Price,Author_name) Values (1006,'C',1999,'Cyberia')";

			Statement stmt = conn.createStatement();
			int i = stmt.executeUpdate(sql);
			if (i > 0)
				System.out.println("Record Inserted Successfully..............!");
			else
				System.out.println("Record Denied....");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
