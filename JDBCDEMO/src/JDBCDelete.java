import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCDelete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";

			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter BookId Which you wamt to delete in the Table:");
			int id = sc.nextInt();

			String query = "Delete From Books Where Book_Id=?";
			PreparedStatement stmt = conn.prepareStatement(query);
			stmt.setInt(1, id);
			int r = stmt.executeUpdate();
			System.out.println("Rows Affected : " + r);
			sc.close();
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
