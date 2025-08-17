package Saturday_Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable_Customer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			String query = "CREATE TABLE Customer(Cust_Id INT PRIMARY KEY,Cust_Name VARCHAR(10),Cust_City VARCHAR(10),Industry_Type VARCHAR(10))";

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
