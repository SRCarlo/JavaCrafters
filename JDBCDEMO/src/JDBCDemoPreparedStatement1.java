import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCDemoPreparedStatement1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";

			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Book Id : ");
			int id = sc.nextInt();

			System.out.println("Enter Book Name : ");
			String bname = sc.next();

			System.out.println("Enter Book Price : ");
			int price = sc.nextInt();

			System.out.println("Enter Book Author Name : ");
			String aname = sc.next();

			String query = "insert into Books values(?,?,?,?)";
			PreparedStatement stmt = conn.prepareStatement(query);

			stmt.setInt(1, id);
			stmt.setString(2, bname);
			stmt.setInt(3, price);
			stmt.setString(4, aname);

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
