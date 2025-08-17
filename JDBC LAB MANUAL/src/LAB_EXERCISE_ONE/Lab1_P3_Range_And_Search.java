package LAB_EXERCISE_ONE;

import java.sql.*;
import java.util.Scanner;

public class Lab1_P3_Range_And_Search {

	@SuppressWarnings("resource")
	public static void main(String[] args) {

		try {

			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Scanner sc = new Scanner(System.in);
			System.out.println("What You Want to Search By Range OR Search By Product_code : \n");
			System.out.println("1.Search By Price Range");
			System.out.println("2.Search By Product Code");
			System.out.println("Enter Your Choice(1 or 2) : ");
			int choice = sc.nextInt();

			if (choice == 1) {
				System.out.println("Enter the Amount of Lower-Limit : ");
				int lowlimit = sc.nextInt();
				System.out.println("Enter the Amount of Upper-Limit : ");
				int highlimit = sc.nextInt();

				String sql = "SELECT * FROM Products WHERE Price BETWEEN ? AND ?";
				PreparedStatement stmt = conn.prepareStatement(sql);
				stmt.setInt(1, lowlimit);
				stmt.setInt(2, highlimit);

				ResultSet rs = stmt.executeQuery();
				if (rs.next()) {
					System.out.println("\n---------------------Product In Price Range --------------------");
					do {
						System.out.println("Product Code : " + rs.getString(1) + ".");
						System.out.println("Product Name : " + rs.getString(2) + ".");
						System.out.println("Product Price : " + rs.getString(3) + ".");
						System.out.println("----------------------------------------------------------");
					} while (rs.next());
				} else {
					System.out.println("No Product Found in the Specific Range.......");
				}
				rs.close();
				stmt.close();

			} else if (choice == 2) {

				sc.nextLine();
				System.out.println("Enter The Product Code : ");
				String pcode = sc.nextLine();

				String query = "SELECT * FROM Products WHERE Product_code = ?";
				PreparedStatement stmt = conn.prepareStatement(query);
				stmt.setString(1, pcode);

				ResultSet rs = stmt.executeQuery();
				if (rs.next()) {
					System.out.println("\n---------------------Product By Product Code --------------------");
					System.out.println("Product Code : " + rs.getString(1) + ".");
					System.out.println("Product Name : " + rs.getString(2) + ".");
					System.out.println("Product Price : " + rs.getString(3) + ".");
				} else {
					System.out.println("No Product Found with the Given Product Code.......");
				}
				rs.close();
				stmt.close();

			} else {
				System.out.println("Invalid Choice. Please Enter Correct Choice..............");
			}

			conn.close();

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
