package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Q7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();

			String sql = "SELECT last_name, salary, hire_date FROM employees " +
			        "WHERE EXTRACT(YEAR FROM hire_date) = 2006";

			ResultSet resultSet = stmt.executeQuery(sql);
			 System.out.println("Last Name\tSalary\tHire Date");
			 while (resultSet.next()) {
			     String lastName = resultSet.getString("last_name");
			     double salary = resultSet.getDouble("salary");
			     java.sql.Date hireDate = resultSet.getDate("hire_date");

			     System.out.println(lastName + "\t" + salary + "\t" + hireDate);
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
