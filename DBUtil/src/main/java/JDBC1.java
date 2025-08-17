import java.beans.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBC1 {

	public static void main(String[] args) {
		try {
			Connection conn = DBUtil.getconn();
			System.out.println("Connection Established...................");
			Statement st =  conn.createStatement();
			String sql = "delete Books where book_id=104";
			ResultSet rs =  st.executeQuery("Select * from Books");
			boolean b=st.execute();
			System.out.println(b);
			conn.close();
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
