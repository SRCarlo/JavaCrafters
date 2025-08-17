package Saturday_Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable_Orders {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			String query = "CREATE TABLE Orders (" + "Order_Number INT PRIMARY KEY, " + "Order_Date DATE, "
					+ "Cust_Id INT, " + "Salesperson_Id INT, " + "Amount NUMERIC, "
					+ "CONSTRAINT fk_Cust FOREIGN KEY (Cust_Id) REFERENCES Customer(Cust_Id), "
					+ "CONSTRAINT fk_Salesperson FOREIGN KEY (Salesperson_Id) REFERENCES Salesperson(Id)" + ")";

			Statement stmt = conn.createStatement();
			int rs = stmt.executeUpdate(query);

			if (rs == 0) {
				System.out.println("Table Created Successfully!");
			} else {
				System.out.println("Something Went Wrong..............");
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
