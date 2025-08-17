package LAB_EXERCISE_ONE;

import java.sql.*;

public class Lab1_P4_Display {

	public static void main(String[] args) {

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();

			String totalProductsQuery = "SELECT COUNT(*) AS total FROM Products";
			String minPriceQuery = "SELECT Product_code, Product_name, Price FROM Products WHERE Price = (SELECT MIN(Price) FROM Products)";
			String maxPriceQuery = "SELECT Product_code, Product_name, Price FROM Products WHERE Price = (SELECT MAX(Price) FROM Products)";
			String avgPriceQuery = "SELECT AVG(Price) AS Average_Price FROM Products";

			ResultSet rsTotal = stmt.executeQuery(totalProductsQuery);
			if (rsTotal.next()) {
				System.out.println("Total number of products: " + rsTotal.getInt("total") + ".");
			}

			ResultSet rsMin = stmt.executeQuery(minPriceQuery);
			if (rsMin.next()) {
				System.out.println("\nProduct with the Lowest Price :");
				System.out.println("  Product Code: " + rsMin.getString("Product_code") + ".");
				System.out.println("  Product Name: " + rsMin.getString("Product_name") + ".");
				System.out.println("  Product Price: " + rsMin.getDouble("Price") + ".");
			}

			ResultSet rsMax = stmt.executeQuery(maxPriceQuery);
			if (rsMax.next()) {
				System.out.println("\nProduct with the Highest Price :");
				System.out.println("  Product Code: " + rsMax.getString("Product_code") + ".");
				System.out.println("  Product Name: " + rsMax.getString("Product_name") + ".");
				System.out.println("  Product Price: " + rsMax.getDouble("Price") + ".");
			}

			ResultSet rsAvg = stmt.executeQuery(avgPriceQuery);
			if (rsAvg.next()) {
				System.out.println("\nAverage price of all products : " + rsAvg.getDouble("Average_Price") + ".");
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
