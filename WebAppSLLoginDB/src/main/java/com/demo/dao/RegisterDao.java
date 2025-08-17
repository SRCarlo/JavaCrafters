package com.demo.dao;

import java.sql.Connection;
import com.demo.bean.RegisterBean;

public interface RegisterDao {
    RegisterBean validateUser(String fname, String lname, String email, String phone, String addr);
}
