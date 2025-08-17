import java.sql.*;

public class JDBCDEMO11_RESULTSET_SCROLL_INSENSITIVE_ReadOnly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";

			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			System.out.println("Connection Established............");
			Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = stmt.executeQuery("Select * From Books");
			rs.first();
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
			rs.absolute(3);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
			rs.absolute(2);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
			rs.relative(2);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
