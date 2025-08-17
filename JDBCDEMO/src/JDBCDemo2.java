import java.sql.*;

public class JDBCDemo2 {

	public static void main(String[] args) {
		// 1. Load & Register the Driver

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			// 2. Create Connection

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			// 3. Create Statement Object
			Statement stmt = conn.createStatement();
			System.out.println("Connection Is Established Successfully.............!");

			// SQL Query

			boolean b = stmt.execute("select * from Books");
			System.out.println("Query Execution T/F ? : " + b);
			
			boolean c = stmt.execute("select * from Author");
			System.out.println("Query Execution T/F ? : " + c);
			

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
