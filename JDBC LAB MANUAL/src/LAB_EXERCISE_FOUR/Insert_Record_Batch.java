package LAB_EXERCISE_FOUR;

import java.sql.*;
import java.util.Scanner;

public class Insert_Record_Batch {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "hr";
		String password = "hr";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection conn = DriverManager.getConnection(url, username, password);

			String insertSQL = "INSERT INTO Employee (employee_id, employee_name, salary, department_id) VALUES (?, ?, ?, ?)";
			PreparedStatement pstmt = conn.prepareStatement(insertSQL);

			Scanner scanner = new Scanner(System.in);

			for (int i = 1; i <= 4; i++) {
				System.out.println("Enter details for employee " + i);

				System.out.print("Employee ID: ");
				int empId = scanner.nextInt();

				System.out.print("Employee Name: ");
				scanner.nextLine(); // Consume newline
				String empName = scanner.nextLine();

				System.out.print("Salary: ");
				double salary = scanner.nextDouble();

				System.out.print("Department ID: ");
				int deptId = scanner.nextInt();

				pstmt.setInt(1, empId);
				pstmt.setString(2, empName);
				pstmt.setDouble(3, salary);
				pstmt.setInt(4, deptId);

				pstmt.addBatch();
			}

			int[] updateCounts = pstmt.executeBatch();
			System.out.println("Inserted " + updateCounts.length + " records successfully!");

			pstmt.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
