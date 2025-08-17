package LAB_EXERCISE_ONE;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Lab1_P1_CreateTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			String sql = "Create table Products(Product_code int primary key,Product_name varchar2(100),Price number)";

			Statement stmt = conn.createStatement();
			int rs = stmt.executeUpdate(sql);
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
