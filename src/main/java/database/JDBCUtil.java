
package database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;


public class JDBCUtil {

	public static Connection getConnection() throws ClassNotFoundException {
		Connection c = null;
		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			String url = "jdbc:sqlserver://localhost:1433; databaseName=QuanLyVeTau; encrypt=true; trustServerCertificate=true";
			String userName = "sa";
			String passWord = "minhhang";
			c = DriverManager.getConnection(url, userName, passWord);

		} catch (SQLException e) {
			// TODO: handle exception
		}
		return c;
	}

	public static void PrintInfo(Connection c) {
		if (c != null) {
			try {
				DatabaseMetaData mtdt = c.getMetaData();
				System.out.println(mtdt.getDatabaseProductName());
				System.out.println(mtdt.getDatabaseProductVersion());
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public static void closeConnection(Connection c) {
		try {
			if (c != null) {
				c.close();
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
