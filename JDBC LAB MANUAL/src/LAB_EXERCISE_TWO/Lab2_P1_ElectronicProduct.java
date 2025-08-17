package LAB_EXERCISE_TWO;

/*
Problem Statement 1
Create a class and write a method - static Connection getConnection (); This method will return Connection object.
Write a menu driven program to perform the following operations:
1. Search all products of a particular brand. The brand name should be accepted from the user.
2. Insert a new record in the Product table using PreparedStatement.
3. Delete a record from the table based on pcode. pcode should be accepted from the user.
4. Update a record in the table based on pcode. pcode should be accepted from the user.
5. Display all the records.
Note: Write 5 different methods to perform the above-mentioned operations.
 */

import java.sql.*;
import java.util.Scanner;

public class Lab2_P1_ElectronicProduct {

	public static String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	private static Connection conn = null;

	public static Connection getConnection() {
		if (conn == null) {
			try {
				conn = DriverManager.getConnection(url, "hr", "hr");
				conn.setAutoCommit(true);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return conn;
	}

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
	    Class.forName("oracle.jdbc.driver.OracleDriver");
	    getConnection();

	    Scanner sc = new Scanner(System.in);
	    boolean exit = false;

	    while (!exit) {
	        try {
	            System.out.println("\nMenu Driven Program to Search, Insert, Delete, and Update the Data.");
	            System.out.println();
	            System.out.println("1. Search product with brand name.");
	            System.out.println("2. Insert new record.");
	            System.out.println("3. Delete record with product code.");
	            System.out.println("4. Update record with product code.");
	            System.out.println("5. Display all available records.");
	            System.out.println("6. Exit.\n");

	            System.out.print("Enter your choice: ");
	            if (!sc.hasNextInt()) {
	                System.out.println("Invalid input! Please enter a number between 1 and 6.");
	                sc.nextLine();
	                continue;
	            }

	            int choice = sc.nextInt();
	            sc.nextLine();

	            switch (choice) {
	                case 1:
	                    productSearch();
	                    break;
	                case 2:
	                    insertRecord();
	                    break;
	                case 3:
	                    deleteRecord();
	                    break;
	                case 4:
	                    updateRecord();
	                    break;
	                case 5:
	                    displayRecords();
	                    break;
	                case 6:
	                    exit = true;
	                    System.out.println("Exiting the program...");
	                    break;
	                default:
	                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");
	                    break;
	            }
	        } catch (Exception e) {
	            System.out.println("An error occurred: " + e.getMessage());
	            sc.nextLine();
	        }
	    }

	    sc.close();
	    if (conn != null) {
	        conn.close();
	    }

	    System.out.println("Program exited successfully.");
	}

	public static void productSearch() throws SQLException {
	    try (Scanner sc = new Scanner(System.in)) {
	        System.out.print("Enter brand name which you want to search: ");
	        String brandName = sc.next();

	        String query = "SELECT * FROM ElectronicProducts WHERE brand = ?";
	        try (PreparedStatement st = conn.prepareStatement(query)) {
	            st.setString(1, brandName);
	            ResultSet rs = st.executeQuery();

	            boolean found = false;
	            System.out.println("Product Details:");
	            System.out.println("---------------------------------------");
	            while (rs.next()) {
	                found = true;
	                System.out.println(rs.getInt("pcode") + " " + rs.getString("pname") + " " + rs.getString("brand")
	                        + " " + rs.getInt("price"));
	            }

	            if (!found) {
	                System.out.println("No data found for the brand: " + brandName);
	            }
	        }
	    }
	}

	public static void insertRecord() throws SQLException {
		String query = "INSERT INTO ElectronicProducts VALUES (?, ?, ?, ?)";
		try (PreparedStatement st = conn.prepareStatement(query)) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter product code: ");
			int pcode = sc.nextInt();
			System.out.print("Enter product name: ");
			String pname = sc.next();
			System.out.print("Enter brand name: ");
			String brand = sc.next();
			System.out.print("Enter price: ");
			int price = sc.nextInt();

			st.setInt(1, pcode);
			st.setString(2, pname);
			st.setString(3, brand);
			st.setInt(4, price);

			int rows = st.executeUpdate();
			if (rows > 0) {
				System.out.println("Record inserted successfully. Rows affected: " + rows);
			} else {
				System.out.println("Failed to insert the record.");
			}
		}
	}

	public static void deleteRecord() throws SQLException {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Enter the product code to delete: ");
			int pcode = sc.nextInt();

			String query = "DELETE FROM ElectronicProducts WHERE pcode = ?";
			try (PreparedStatement st = conn.prepareStatement(query)) {
				st.setInt(1, pcode);

				int rows = st.executeUpdate();
				if (rows > 0) {
					System.out.println("Record deleted successfully.");
					System.out.println("Rows affected: " + rows);
				} else {
					System.out.println("No record found with product code: " + pcode);
				}
			}
		}
	}

	public static void updateRecord() throws SQLException {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Enter the product code to update: ");
			int pcode = sc.nextInt();

			System.out.print("Enter new product name: ");
			String pname = sc.next();
			System.out.print("Enter new brand name: ");
			String brand = sc.next();
			System.out.print("Enter new price: ");
			int price = sc.nextInt();

			String query = "UPDATE ElectronicProducts SET pname = ?, brand = ?, price = ? WHERE pcode = ?";
			try (PreparedStatement st = conn.prepareStatement(query)) {
				st.setString(1, pname);
				st.setString(2, brand);
				st.setInt(3, price);
				st.setInt(4, pcode);

				int rows = st.executeUpdate();
				if (rows > 0) {
					System.out.println("Record updated successfully.");
					System.out.println("Rows affected: " + rows);
				} else {
					System.out.println("No record found with product code: " + pcode);
				}
			}
		}
	}

	public static void displayRecords() throws SQLException {
		String query = "SELECT * FROM ElectronicProducts";
		try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(query)) {
			boolean found = false;
			System.out.println("Product Details:");
			System.out.println("-----------------------------------------------------");
			while (rs.next()) {
				found = true;
				System.out.println(rs.getInt("pcode") + " " + rs.getString("pname") + " " + rs.getString("brand") + " "
						+ rs.getInt("price"));
				System.out.println("-----------------------------------------------------");
			}

			if (!found) {
				System.out.println("No records found in the database.");
			}
		}
	}
}
