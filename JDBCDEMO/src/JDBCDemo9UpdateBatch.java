import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDemo9UpdateBatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");
			conn.setAutoCommit(false);
			Statement stmt = conn.createStatement();

//			stmt.addBatch("insert into Books values (1013,'RWD',7899,'Panda')");
//			stmt.addBatch("insert into Books values (1014,'React',4899,'Tacaz')");
			stmt.addBatch("delete  Books where Book_Id = 1013");
			stmt.addBatch("delete  Books where Book_Id = 1014");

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
