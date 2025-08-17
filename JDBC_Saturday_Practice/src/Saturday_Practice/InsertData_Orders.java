package Saturday_Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData_Orders {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");
			Statement stmt = conn.createStatement();

			stmt.executeUpdate("INSERT INTO Orders (Order_Number, Order_Date, Cust_Id, Salesperson_Id, Amount) \r\n"
					+ "VALUES (10, TO_DATE('1996-08-02', 'YYYY-MM-DD'),4,2,2400)");
			stmt.executeUpdate("INSERT INTO Orders (Order_Number, Order_Date, Cust_Id, Salesperson_Id, Amount) \r\n"
					+ "VALUES (20, TO_DATE('1999-01-30', 'YYYY-MM-DD'),4,5,1800)");
			stmt.executeUpdate("INSERT INTO Orders (Order_Number, Order_Date, Cust_Id, Salesperson_Id, Amount) \r\n"
					+ "VALUES (30,TO_DATE('1995-07-14', 'YYYY-MM-DD'),9,1,460)");
			stmt.executeUpdate("INSERT INTO Orders (Order_Number, Order_Date, Cust_Id, Salesperson_Id, Amount) \r\n"
					+ "VALUES (40,TO_DATE('1998-01-29', 'YYYY-MM-DD'),7,2,540)");
			stmt.executeUpdate("INSERT INTO Orders (Order_Number, Order_Date, Cust_Id, Salesperson_Id, Amount) \r\n"
					+ "VALUES (50,TO_DATE('1998-02-03', 'YYYY-MM-DD'),6,7,600)");
			stmt.executeUpdate("INSERT INTO Orders (Order_Number, Order_Date, Cust_Id, Salesperson_Id, Amount) \r\n"
					+ "VALUES (60,TO_DATE('1998-03-02', 'YYYY-MM-DD'),6,7,720)");
			stmt.executeUpdate("INSERT INTO Orders (Order_Number, Order_Date, Cust_Id, Salesperson_Id, Amount) \r\n"
					+ "VALUES (70,TO_DATE('1998-05-06', 'YYYY-MM-DD'),9,7,150)");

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
