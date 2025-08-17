package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Q1 {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			// 2. Create Connection

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			// 3. Create Statement Object
			Statement stmt = conn.createStatement();

			// SQL Query

			String sql = "select last_name,Salary from employees where salary >12000";
			int r = stmt.executeUpdate(sql);
			System.out.println("There are " + r + " Records....!");
			System.out.println();
			ResultSet i = stmt.executeQuery(sql);
			while (i.next()) {
				String lastName = i.getString("last_name");
				double salary = i.getDouble("Salary");
				System.out.println("Last Name: " + lastName + ", Salary: " + salary);

			}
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
