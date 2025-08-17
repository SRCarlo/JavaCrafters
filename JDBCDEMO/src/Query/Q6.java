package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Q6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();

			String sql = "SELECT last_name, salary AS dept_wise FROM employees "
					+ "WHERE salary BETWEEN 5000 AND 12000 " + "AND department_id IN (10, 20)";

			ResultSet resultSet = stmt.executeQuery(sql);
			System.out.println("Last Name\tSalary (Dept Wise)");
			while (resultSet.next()) {
				String lastName = resultSet.getString("last_name");
				double salary = resultSet.getDouble("dept_wise");

				System.out.println(lastName + "\t\t" + salary);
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
