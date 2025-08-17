import java.sql.*;
//
//public class JDBCDEMO11_RESULTSET_SCROLL_UpdateTable {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		try {
//			Class.forName("oracle.jdbc.driver.OracleDriver");
//
//			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
//
//			Connection conn = DriverManager.getConnection(url, "hr", "hr");
//
//			System.out.println("Connection Established............");
//			Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
//			ResultSet rs = stmt.executeQuery("Select * From Books");
//			if (rs.absolute(5)) {
//				rs.updateString("Book_Name", "ReactJS");
//				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
//				rs.updateRow();
//			} else {
//				System.out.println("There are fewer than 5 rows in the result set.");
//			}
//			rs.close();
//			stmt.close();
//			conn.close();
//		} catch (ClassNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//	}
//
//}

public class JDBCDEMO11_RESULTSET_SCROLL_UpdateTable {
	public static void main(String[] args) {
		Connection conn;
		Statement stmt;
		ResultSet rs;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "hr", "hr");

			conn.setAutoCommit(false);

			stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);

			rs = stmt.executeQuery("SELECT Book_Id, Book_name, Price, Author_Name FROM Books WHERE Book_Name = 'Java'");

			boolean rowFound = false;
			while (rs.next()) {
				if (rs.getInt("book_id") == 1004) {
					rowFound = true;
					rs.updateString("book_name", "C++");
					rs.updateRow();
					System.out.println("Book Name Updated Successfully..........");
					break;

				}
			}
			if (!rowFound) {
				System.out.println("Book name not found...........");
			}
			rs.close();
			stmt.close();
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
