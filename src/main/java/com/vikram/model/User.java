package com.vikram.model;

public class User {
	private int userId;
	private String fullname;
    private String email;
    private String MobileNumber;
    private String password;
    
    public User() {
    	
    }
	public String getFullname() {
		return fullname;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobileNumber() {
		return MobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		MobileNumber = mobileNumber;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public static void main(String[] args) {

	}
	public  User(String fn,String mail, String mobile, String pass) {
		this.fullname = fn;
		this.email = mail;
		this.MobileNumber = mobile;
		this.password = pass;
	}


}
