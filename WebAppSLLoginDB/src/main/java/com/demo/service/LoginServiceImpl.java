package com.demo.service;

import java.sql.Connection;
import java.util.List;
import com.demo.bean.LoginBean;
import com.demo.dao.LoginDao;
import com.demo.dao.LoginDaoImpl;

public class LoginServiceImpl implements LoginService {
	LoginDao logindao = new LoginDaoImpl();

	public LoginBean validateUser(String username, String password) {
		return logindao.validateUser(username, password);
	}

	public List<LoginBean> getAllUsers(Connection conn) {
		return logindao.getAllUsers(conn);
	}
}
