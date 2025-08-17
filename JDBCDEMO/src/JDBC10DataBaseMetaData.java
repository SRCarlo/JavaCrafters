import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBC10DataBaseMetaData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DatabaseMetaData dbmb;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "hr", "hr");
			dbmb = conn.getMetaData();

			System.out.println("\nDriver Name : " + dbmb.getDriverName());
			System.out.println("\nDataBase Product : " + dbmb.getDatabaseProductName());
			System.out.println("\nDataBase Product Version : " + dbmb.getDatabaseProductVersion());
			System.out.println("\nDriver Version : " + dbmb.getDriverVersion());
			System.out.println("\nUser Name : " + dbmb.getUserName());
			System.out.println("\nQuote String : " + dbmb.getIdentifierQuoteString());
			System.out.println("\nSQL KeyWord : " + dbmb.getSQLKeywords());
			System.out.println("\nNumeric Functions: " + dbmb.getNumericFunctions());
			System.out.println("\nString Functions : " + dbmb.getStringFunctions());
			System.out.println("\nSystem Functions : " + dbmb.getSystemFunctions());
			System.out.println("\nTime Date Functions : " + dbmb.getTimeDateFunctions());
			System.out.println("\nSearch String : " + dbmb.getSearchStringEscape());
			String[] tableTypes = { "TABLE" };
			ResultSet allTables = dbmb.getTables(null, null, null, tableTypes);
			while (allTables.next()) {
				String table_name = allTables.getString("TABLE_NAME");
				System.out.println("Table_Name" + table_name);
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
