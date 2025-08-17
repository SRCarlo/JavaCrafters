package com.demo.dao;

import java.sql.Connection;
import java.util.List;
import com.demo.bean.LoginBean;

public interface LoginDao {
	LoginBean validateUser(String username, String password);

	List<LoginBean> getAllUsers(Connection conn);
}
