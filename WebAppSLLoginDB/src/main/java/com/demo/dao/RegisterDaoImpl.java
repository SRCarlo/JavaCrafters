package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.demo.bean.RegisterBean;

public class RegisterDaoImpl implements RegisterDao {
	public RegisterBean validateUser(String fname, String lname, String email, String phone, String addr) {
		RegisterBean lb = null;
		Connection conn = DBUtil.getConn();
		String query = "select * from Users where username=? and password=?";
		try {
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, fname);
			ps.setString(2, lname);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				lb = new RegisterBean();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
