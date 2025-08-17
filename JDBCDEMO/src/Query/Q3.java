package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Q3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();

			String sql = "SELECT last_name, salary FROM employees WHERE salary BETWEEN 5000 AND 12000";
			int count = 0;
			ResultSet rs = stmt.executeQuery(sql);
			System.out.printf("%-20s %-10s%n", "Last Name", "Salary");
			System.out.println("------------------------------");
			while (rs.next()) {
				String lastName = rs.getString("last_name");
				if (lastName == null) {
					lastName = "N/A";
				}
				double salary = rs.getDouble("salary");

				System.out.printf("%-20s %-10.2f%n", lastName, salary);
				
				count++;

			}

			rs.close();
			stmt.close();
			conn.close();
			System.out.println();
			System.out.println("There are " + count + " records.");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
