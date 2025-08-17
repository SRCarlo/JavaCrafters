/*CREATE OR REPLACE PROCEDURE IncrementSalary(     
    emp_id IN NUMBER,
    percentIncrease IN NUMBER
)
AS
BEGIN
    UPDATE Employee
    SET salary = salary + (salary * percentIncrease / 100)
    WHERE employee_id = emp_id;
END;
/
*/

/*CREATE OR REPLACE PROCEDURE GetInformation(
    emp_id IN NUMBER,
    emp_name OUT VARCHAR2,
    emp_salary OUT NUMBER
)
AS
BEGIN
    SELECT employee_name, salary
    INTO emp_name, emp_salary
    FROM Employee
    WHERE employee_id = emp_id;
END;
/
 */

package LAB_EXERCISE_THREE;

import java.sql.*;

public class Lab3_P1_ApplyDiscount_And_GetInfo {
	public static void main(String[] args) {
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String username = "hr";
		String password = "hr";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection conn = DriverManager.getConnection(url, username, password);

			CallableStatement incrementStmt = conn.prepareCall("{CALL IncrementSalary(?, ?)}");
			incrementStmt.setInt(1, 1);
			incrementStmt.setDouble(2, 10.0);
			incrementStmt.execute();
			System.out.println("Salary updated successfully!");

			CallableStatement getInfoStmt = conn.prepareCall("{CALL GetInformation(?, ?, ?)}");
			getInfoStmt.setInt(1, 1);
			getInfoStmt.registerOutParameter(2, Types.VARCHAR);
			getInfoStmt.registerOutParameter(3, Types.DECIMAL);
			getInfoStmt.execute();

			String name = getInfoStmt.getString(2);
			double salary = getInfoStmt.getDouble(3);

			System.out.println("Employee Name: " + name);
			System.out.println("Employee Salary: " + salary);

			incrementStmt.close();
			getInfoStmt.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
