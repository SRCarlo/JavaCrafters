package com.Practice.www;

import java.sql.*;
import java.util.Scanner;

public class CRUD_Operation {

	public static void main(String[] args) {
		Connection conn = null;
		Scanner scanner = new Scanner(System.in);

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			conn = DriverManager.getConnection(url, "hr", "hr");
			conn.setAutoCommit(true);
			System.out.println("---------------------------------------------------");
			System.out.println("Connected to the database successfully!");

			while (true) {
				System.out.println("\nSelect an operation:");
				System.out.println("1. Create Tractor");
				System.out.println("2. Read Tractors");
				System.out.println("3. Update Tractor");
				System.out.println("4. Delete Tractor");
				System.out.println("5. Exit");
				System.out.println("---------------------------------------------------");
				System.out.print("Enter your choice: ");

				int choice = scanner.nextInt();
				switch (choice) {
				case 1:
					createTractor(conn, scanner);
					break;
				case 2:
					readTractors(conn);
					break;
				case 3:
					updateTractor(conn, scanner);
					break;
				case 4:
					deleteTractor(conn, scanner);
					break;
				case 5:
					System.out.println("Exiting...");
					return;
				default:
					System.out.println("Invalid choice. Please try again.");
					System.out.println("---------------------------------------------------");
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			if (conn != null) {
				try {
					conn.close();
					System.out.println("Database connection closed.");
				} catch (SQLException e) {
					System.out.println("Failed to close connection: " + e.getMessage());
				}
			}
			scanner.close();
		}
	}

	// 1. Create Operation
	public static void createTractor(Connection conn, Scanner scanner) throws SQLException {
		System.out.print("Enter tractor ID: ");
		int tractorId = scanner.nextInt();

		System.out.print("Enter tractor model name: ");
		scanner.nextLine();
		String modelName = scanner.nextLine();

		System.out.print("Enter tractor company name: ");
		String companyName = scanner.nextLine();

		System.out.print("Enter tractor color: ");
		String color = scanner.nextLine();

		String sql = "INSERT INTO tractors (tractor_id, model_name, company_name, color) VALUES (?, ?, ?, ?)";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, tractorId);
			pstmt.setString(2, modelName);
			pstmt.setString(3, companyName);
			pstmt.setString(4, color);

			int rowsInserted = pstmt.executeUpdate();
			System.out.println("Tractor added successfully! Rows inserted: " + rowsInserted);
		} catch (SQLException e) {
			if (e.getErrorCode() == 1) {
				System.out.println("Error: Tractor ID " + tractorId + " already exists.");
				System.out.println("---------------------------------------------------");
			} else {
				System.out.println("Error: " + e.getMessage());
				System.out.println("---------------------------------------------------");
			}
		}
	}

	// 2. Read Operation
	public static void readTractors(Connection conn) throws SQLException {
		String sql = "SELECT * FROM tractors";
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
			System.out.println("\nTractor Details:");
			System.out.println("---------------------------------------------------");
			while (rs.next()) {
				int id = rs.getInt("tractor_id");
				String modelName = rs.getString("model_name");
				String companyName = rs.getString("company_name");
				String color = rs.getString("color");

				System.out.printf("\nID: %d, \nModel: %s, \nCompany: %s, \nColor: %s.\n", id, modelName, companyName,
						color);
				System.out.println("---------------------------------------------------");
			}
		}
	}

	// 3. Update Operation
	public static void updateTractor(Connection conn, Scanner scanner) throws SQLException {
		System.out.print("Enter tractor ID to update: ");
		int id = scanner.nextInt();

		System.out.print("Enter new tractor color: ");
		scanner.nextLine();
		String newColor = scanner.nextLine();

		String sql = "UPDATE tractors SET color = ? WHERE tractor_id = ?";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, newColor);
			pstmt.setInt(2, id);

			int rowsUpdated = pstmt.executeUpdate();
			if (rowsUpdated > 0) {
				System.out.println("Tractor updated successfully!");
				System.out.println("---------------------------------------------------");
			} else {
				System.out.println("Tractor with ID " + id + " not found.");
				System.out.println("---------------------------------------------------");
			}
		}
	}

	// 4. Delete Operation
	public static void deleteTractor(Connection conn, Scanner scanner) throws SQLException {
		System.out.print("Enter tractor ID to delete: ");
		int id = scanner.nextInt();

		String sql = "DELETE FROM tractors WHERE tractor_id = ?";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, id);

			int rowsDeleted = pstmt.executeUpdate();
			if (rowsDeleted > 0) {
				System.out.println("Tractor deleted successfully!");
				System.out.println("---------------------------------------------------");
			} else {
				System.out.println("Tractor with ID " + id + " not found.");
				System.out.println("---------------------------------------------------");
			}
		}
	}
}
