import java.sql.SQLException;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;

public class JDBCDEMO12_ROWSET_PROVIDER_JDBCROWSET_CACHEDROWSET {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			// JdbcRowSet

			JdbcRowSet rowset = RowSetProvider.newFactory().createJdbcRowSet();
			rowset.setUrl("jdbc:oracle:thin:@localhost:1521:orcl");
			rowset.setUsername("hr");
			rowset.setPassword("hr");
			rowset.setCommand("Select * From Tractors");
			rowset.execute();
			while (rowset.next()) {
				System.out.println(" " + rowset.getInt(1) + " " + rowset.getString(2) + " " + rowset.getString(3) + " "
						+ rowset.getString(4));
			}

			// CachedRowSet

			CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
			crs.populate(rowset);// populate (copy)the data (records)into RowSet.
//			rowset.next();
			rowset.close();// Connection is Closed.

			while (crs.next()) {
				System.out.println(
						" " + crs.getInt(1) + " " + crs.getString(2) + " " + crs.getString(3) + " " + crs.getString(4));
			}
			crs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
