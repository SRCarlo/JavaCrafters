import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCDemoPreparedStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";

			Connection conn = DriverManager.getConnection(url, "hr", "hr");
			String query = "insert into Books values(?,?,?,?)";
			PreparedStatement stmt = conn.prepareStatement(query);

			stmt.setInt(1, 1007);
			stmt.setString(2, "Adv.Java");
			stmt.setInt(3, 1899);
			stmt.setString(4, "Anna");

			int r = stmt.executeUpdate();
			System.out.println("Rows Affected : " + r);

			conn.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
