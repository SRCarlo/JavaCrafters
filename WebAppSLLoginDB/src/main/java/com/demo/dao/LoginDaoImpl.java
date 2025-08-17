package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.demo.bean.LoginBean;

public class LoginDaoImpl implements LoginDao {
	public LoginBean validateUser(String username, String password) {
		LoginBean lb = null;
		Connection conn = DBUtil.getConn();
		String query = "select * from Users where username=? and password=?";
		try {
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, username);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				lb = new LoginBean();
				lb.setUsername(rs.getString(1));
				lb.setPassword(rs.getString(2));
				lb.setRole(rs.getString(3));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lb;
	}

	public List<LoginBean> getAllUsers(Connection conn) {
		List<LoginBean> l = new ArrayList<>();
		try {
			String query = "select * from Users";
			ResultSet rs = conn.createStatement().executeQuery(query);
			while (rs.next()) {
				LoginBean lb = new LoginBean();
				lb.setUsername(rs.getString(1));
				lb.setPassword(rs.getString(2));
				lb.setRole(rs.getString(3));
				l.add(lb);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return l;
	}
}
