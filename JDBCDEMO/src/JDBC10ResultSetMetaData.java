import java.sql.*;

public class JDBC10ResultSetMetaData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");

			Statement stmt = conn.createStatement();
			String query = "Select * From Tractors";
			ResultSet rs = stmt.executeQuery(query);
			ResultSetMetaData resultsetmetadata = rs.getMetaData();

			System.out.println("Column Count:" + " " + resultsetmetadata.getColumnCount() + ".");
			System.out.println("-----------------------------------------------------------------");
			String col1 = resultsetmetadata.getColumnName(1);
			String col2 = resultsetmetadata.getColumnName(2);
			String col3 = resultsetmetadata.getColumnName(3);
			String col4 = resultsetmetadata.getColumnName(4);
			System.out.println(col1 + " " + col2 + " " + col3 + " " + col4);
			System.out.println("-----------------------------------------------------------------");
			while (rs.next()) {
				System.out.println(
						rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4));
				System.out.println("----------------------------");
			}

			System.out.println("_________________________________________________________________");
			System.out.println("Information Related Your Resultset");
			System.out.println("-----------------------------------------------------------------");
			System.out.println("First Column : " + resultsetmetadata.getCatalogName(1));
			System.out.println("Second Column : " + resultsetmetadata.getCatalogName(2));
			System.out.println("Third Column : " + resultsetmetadata.getCatalogName(3));
			System.out.println("Forth Column : " + resultsetmetadata.getCatalogName(4));

			System.out.println("-----------------------------------------------------------------");
			System.out.println("First Column : " + resultsetmetadata.getColumnDisplaySize(1));
			System.out.println("Second Column : " + resultsetmetadata.getColumnDisplaySize(2));
			System.out.println("Third Column : " + resultsetmetadata.getColumnDisplaySize(3));
			System.out.println("Forth Column : " + resultsetmetadata.getColumnDisplaySize(4));

			System.out.println("-----------------------------------------------------------------");
			System.out.println("First Column : " + resultsetmetadata.getColumnTypeName(1));
			System.out.println("Second Column : " + resultsetmetadata.getColumnTypeName(2));
			System.out.println("Third Column : " + resultsetmetadata.getColumnTypeName(3));
			System.out.println("Forth Column : " + resultsetmetadata.getColumnTypeName(4));
			System.out.println("-----------------------------------------------------------------");

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
