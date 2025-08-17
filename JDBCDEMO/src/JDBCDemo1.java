import java.sql.*;

public class JDBCDemo1 {

	public static void main(String[] args) {
		// 1. Load & Register the Driver

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			// 2. Create Connection

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			// 3. Create Statement Object
			String sql = "select * from Employees ";
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				System.out.println(" " + rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3)+ " "+rs.getInt(8));
			}

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
