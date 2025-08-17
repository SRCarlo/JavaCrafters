package com.demo.service;

import com.demo.bean.RegisterBean;

public interface RegisterService {
	RegisterBean validateUser(String fname, String lname, String email, String phone, String addr);
}
