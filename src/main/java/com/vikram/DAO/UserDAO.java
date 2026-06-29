package com.vikram.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vikram.utility.DBconnection;
import com.vikram.DAO.UserDAO;
import com.vikram.model.JobApplication;
import com.vikram.model.User;

public class UserDAO implements UserDAOInterface {
	Connection con = null;
	String status = "fail";
	int count = 0;

	@Override
	public String getUserData(User u) {
		try {

			DBconnection dbcon = new DBconnection();
			con = dbcon.getConnection();
			PreparedStatement ps = con
					.prepareStatement("insert into users (full_name,email,mobile,password) values(?,?,?,?)");
			ps.setString(1, u.getFullname());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getMobileNumber());
			ps.setString(4, u.getPassword());

			int n = ps.executeUpdate();
			if (n > 0) {
				
				System.out.println("one row affected");
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return status;
	}

	@Override
	public String getlogin(User u) {
		try {

			DBconnection dbcon = new DBconnection();
			con = dbcon.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from users where email=? and password=?");
			ps.setString(1, u.getEmail());
			ps.setString(2, u.getPassword());
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				 u.setUserId(rs.getInt("user_id"));
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return status;

	}

	@Override
	public String jobApplication(JobApplication job) {
		try {

			DBconnection dbcon = new DBconnection();
			con = dbcon.getConnection();
			PreparedStatement ps = con.prepareStatement("INSERT INTO applications \"\r\n"
					+ "+ \"(user_id, company_name, job_role,\"\r\n"
					+ "+ \" applied_date, status,\"\r\n" + " "
					+ "+ \" interview_date, notes)\"\r\n"
					+ "+ \" VALUES(?,?,?,?,?,?,?)");

			ps.setInt(1, job.getUserId());
			ps.setString(2, job.getCompanyName());
			ps.setString(3, job.getJobRole());
			ps.setDate(4, job.getAppliedDate());
			ps.setString(5, job.getStatus());
			ps.setDate(6, job.getInterviewDate());
			ps.setString(7, job.getNotes());

			int rows = ps.executeUpdate();

			if (rows>0) {
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return status;
	}

}
