package Saturday_Practice;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData_Customer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");
			Statement stmt = conn.createStatement();

			stmt.executeUpdate(
					"INSERT INTO Customer (Cust_Id,Cust_Name,Cust_City,Industry_Type) VALUES(4, 'Samsonic', 'pleasant', 'J')");
			stmt.executeUpdate(
					"INSERT INTO Customer (Cust_Id,Cust_Name, Cust_City,Industry_Type) VALUES(6, 'Panasung', 'oaktown', 'J')");
			stmt.executeUpdate(
					"INSERT INTO Customer (Cust_Id,Cust_Name,Cust_City,Industry_Type) VALUES(7, 'Samony', 'jackson', 'B')");
			stmt.executeUpdate(
					"INSERT INTO Customer (Cust_Id,Cust_Name,Cust_City,Industry_Type) VALUES(9, 'Orange', 'Jackson', 'B')");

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
