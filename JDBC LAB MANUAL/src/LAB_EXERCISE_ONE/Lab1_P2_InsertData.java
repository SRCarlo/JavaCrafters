package LAB_EXERCISE_ONE;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Lab1_P2_InsertData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");
//			Statement stmt = conn.createStatement();
//
//			stmt.executeUpdate("INSERT INTO Products (Product_code,Product_name,Price) VALUES(101,'Car',10000000)");
//			stmt.executeUpdate("INSERT INTO Products (Product_code,Product_name,Price) VALUES(102,'Bike',1000000)");
//			stmt.executeUpdate("INSERT INTO Products (Product_code,Product_name,Price) VALUES(103,'Truck',9900000)");
//			stmt.executeUpdate("INSERT INTO Products (Product_code,Product_name,Price) VALUES(104,'Boat',17000000)");
//			stmt.executeUpdate("INSERT INTO Products (Product_code,Product_name,Price) VALUES(105,'FighterJet',700000000)");
//			stmt.executeUpdate("INSERT INTO Products (Product_code,Product_name,Price) VALUES(106,'Helicopter',40000000)");
//			stmt.executeUpdate("INSERT INTO Products (Product_code,Product_name,Price) VALUES(107,'Ship',90000000)");
//
//			System.out.println("Data inserted successfully!");

			conn.setAutoCommit(false);
			Statement stmt = conn.createStatement();

			stmt.addBatch("insert into Products values (108,'Submarine',99000000)");
			stmt.addBatch("insert into Products values (109,'Tank',87000920)");
			stmt.addBatch("insert into Products values (110,'Drone',78000920)");
			stmt.addBatch("delete  Products where Product_code = 108");
			stmt.addBatch("delete  Products where Product_code = 109");

			int[] updateCounts = stmt.executeBatch();
			for (int i : updateCounts) {
				System.out.println(" " + i);
			}
			System.out.println();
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
