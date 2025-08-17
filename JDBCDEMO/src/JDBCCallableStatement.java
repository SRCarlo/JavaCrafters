import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCCallableStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";

			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			CallableStatement cstmt = conn.prepareCall("{call price_inc (?,?,?,?)}");
			cstmt.setInt(1, 1012);
			cstmt.setString(2, "Ruby");
			cstmt.setInt(3, 3990);
			cstmt.setString(4, "Lala");
			cstmt.execute();
			System.out.println( );
			System.out.println("Record Added Successfully............");
			conn.close();
			cstmt.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
