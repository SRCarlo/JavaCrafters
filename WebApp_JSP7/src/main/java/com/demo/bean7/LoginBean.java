package com.demo.bean7;

public class LoginBean {
	private String user, pass;
	public boolean validateUser;

	public LoginBean() {
		super();
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}

	@Override
	public String toString() {
		return "LoginBean [user=" + user + ", pass=" + pass + "]";
	}

	public boolean validateUser() {
		if(user.equals("Seed")&&(pass.equals("Seed")))
				return true;
		else
			return false;
	}

}
