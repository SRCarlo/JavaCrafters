package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

public class Q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();

			String sql = "SELECT * FROM employees WHERE employee_id = 175";

			ResultSet rs = stmt.executeQuery(sql);
			System.out.printf("%-12s %-15s %-15s %-30s %-15s %-12s %-10s %-10s %-15s %-12s %-15s%n", "Employee Id",
					"First Name", "Last Name", "Email", "Phone Number", "Hire Date", "Job Id", "Salary", "Comm Pct",
					"Manager Id", "Dept Id");
			System.out.println(
					"---------------------------------------------------------------------------------------------------------------------");

			int count = 0;

			while (rs.next()) {
				int Employee_id = rs.getInt("Employee_Id");
				String first_name = rs.getString("First_Name");
				String last_name = rs.getString("Last_Name");
				String email = rs.getString("Email");
				String phone_number = rs.getString("Phone_Number");
				Date hire_date = rs.getDate("Hire_Date");
				String job_id = rs.getString("Job_Id");
				double salary = rs.getDouble("Salary");
				double comm_pct = rs.getDouble("Commission_pct");
				int manager_id = rs.getInt("Manager_Id");
				int department_id = rs.getInt("Department_Id");

				System.out.printf("%-12d %-15s %-15s %-30s %-15s %-12s %-10s %-10.2f %-15.2f %-12d %-15d%n",
						Employee_id, first_name, last_name, email, phone_number, hire_date, job_id, salary, comm_pct,
						manager_id, department_id);

//				System.out.println(" Employee Id: " + Employee_id + ", First Name: " + first_name + ", Last Name: "
//						+ last_name + ", Email: " + email + ", Phone Number: " + phone_number + ", Hire Date: "
//						+ hire_date + ", Job Id: " + job_id + ", Salary: " + salary + ", Commission Pct: " + comm_pct
//						+ ", Manager Id: " + manager_id + ", Department Id: " + department_id + ".");

				System.out.println();

				count++;
			}

			System.out.println("There are " + count + " records.");

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
