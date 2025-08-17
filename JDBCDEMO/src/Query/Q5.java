package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Q5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();

			String sql = "SELECT last_name, department_id FROM employees "
					+ "WHERE department_id = 20 OR department_id = 70 " + "ORDER BY last_name";
			ResultSet rs = stmt.executeQuery(sql);
			System.out.println("Last Name\tDepartment ID");
			while (rs.next()) {
				String lastName = rs.getString("last_name");
				int departmentId = rs.getInt("department_id");

				System.out.println(lastName + "\t\t" + departmentId);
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
