package Saturday_Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData_Salesperson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");
			Statement stmt = conn.createStatement();

			stmt.executeUpdate("INSERT INTO Salesperson (Id, Name, Age, Salary) VALUES(1, 'Abe', 61, 140000)");
			stmt.executeUpdate("INSERT INTO Salesperson (Id, Name, Age, Salary) VALUES(2, 'Bob', 34, 44000)");
			stmt.executeUpdate("INSERT INTO Salesperson (Id, Name, Age, Salary) VALUES(5, 'Chris', 34, 40000)");
			stmt.executeUpdate("INSERT INTO Salesperson (Id, Name, Age, Salary) VALUES(7, 'Dan', 41, 52000)");
			stmt.executeUpdate("INSERT INTO Salesperson (Id, Name, Age, Salary) VALUES(8, 'Ken', 57, 115000)");
			stmt.executeUpdate("INSERT INTO Salesperson (Id, Name, Age, Salary) VALUES(11, 'Joe', 38, 38000)");

			System.out.println("Data inserted successfully!");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
