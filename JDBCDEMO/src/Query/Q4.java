package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Q4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();

			String sql = "SELECT last_name, job_id, hire_date FROM employees "
					+ "WHERE last_name = 'Taylor' OR last_name = 'Vargas' " + "ORDER BY hire_date";
			ResultSet rs = stmt.executeQuery(sql);

			System.out.println("Last Name\tJob ID\t\tHire Date");
			while (rs.next()) {
				String lastName = rs.getString("last_name");
				String jobId = rs.getString("job_id");
				java.sql.Date hireDate = rs.getDate("hire_date");

				System.out.println(lastName + "\t\t" + jobId + "\t" + hireDate);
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
