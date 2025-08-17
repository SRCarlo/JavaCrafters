package com.demo.service;

import com.demo.bean.RegisterBean;
import com.demo.dao.RegisterDao;
import com.demo.dao.RegisterDaoImpl;

public class RegisterServiceImpl implements RegisterService {
	RegisterDao registerdao = new RegisterDaoImpl();

	public RegisterBean validateUser(String fname, String lname, String email, String phone, String addr) {
		return registerdao.validateUser(fname, lname, email, phone, addr);
	}
}
