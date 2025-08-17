import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDEMO11_INSERT_ROW {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			String url = "jdbc:oracle:thin:@localhost:1521:orcl";

			Connection conn = DriverManager.getConnection(url, "hr", "hr");
			@SuppressWarnings("unused")
			Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
			 
			String insertSQL = "INSERT INTO Books (book_id, book_name, author_name, price) VALUES (?, ?, ?, ?)";

			
			 PreparedStatement ps = conn.prepareStatement(insertSQL);

      
			 ps.setInt(1, 101);        
			 ps.setString(2, "Java Basics");  
			 ps.setString(3, "John Doe");     
			 ps.setDouble(4, 29.99);         

			 
			 int rowsInserted = ps.executeUpdate();
			 if (rowsInserted > 0) {
			     System.out.println("A new book was inserted successfully!");
			 }
			} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		
	}

}
