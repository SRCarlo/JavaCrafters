package com.demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	String driver="oracle.jdbc.driver.OracleDriver";
	static String url = "jdbc:oracle:thin:@AGNI:1521:Oracle12c";
	static String user= "java";
	static String passwd = "java";
	
	public static Connection getConn(String driver,String url,
			String user,String passwd)
	{ 
		Connection conn = null;
		try {
	Class.forName("oracle.jdbc.driver.OracleDriver");
		
	conn = DriverManager.getConnection(url,user,passwd);
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
	public static Connection getConn()
	{ 
		Connection conn = null;
		try {
	Class.forName("oracle.jdbc.driver.OracleDriver");
		
	conn = DriverManager.getConnection(url,user,passwd);
		} 
		catch (ClassNotFoundException e) {
	e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
	

	public static Connection getConn(String driver)
	{ //loading driver
		Connection conn = null;
		try {
	Class.forName("oracle.jdbc.driver.OracleDriver");
		
	conn = DriverManager.getConnection(url,user,passwd);
		} 
		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return conn;
	}
}





