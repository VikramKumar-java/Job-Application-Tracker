package com.vikram.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.vikram.model.JobApplication;
import com.vikram.utility.DBconnection;

public class application implements ApplicationDAO {

	Connection con = null;
	String status = "fail";

	@Override
	public String getApplication(JobApplication job) {

		try {

			DBconnection dbcon = new DBconnection();
			con = dbcon.getConnection();

			PreparedStatement ps = con.prepareStatement("INSERT INTO applications "
					+ "(user_id, company_name, job_role, applied_date, status) " + "VALUES(?,?,?,?,?)");

			ps.setInt(1, job.getUserId());
			ps.setString(2, job.getCompanyName());
			ps.setString(3, job.getJobRole());
			ps.setDate(4, job.getAppliedDate());
			ps.setString(5, job.getStatus());

			System.out.println("UserId = " + job.getUserId());

			int n = ps.executeUpdate();

			if (n > 0) {
				status = "success";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	@Override
	public List<JobApplication> getAllApplications(int userId) {

		List<JobApplication> list = new ArrayList<>();

		try {

			DBconnection dbcon = new DBconnection();
			con = dbcon.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM applications WHERE user_id=?");

			ps.setInt(1, userId);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				JobApplication job = new JobApplication();

				job.setAppId(rs.getInt("app_id"));
				job.setUserId(rs.getInt("user_id"));
				job.setCompanyName(rs.getString("company_name"));
				job.setJobRole(rs.getString("job_role"));
				job.setAppliedDate(rs.getDate("applied_date"));
				job.setStatus(rs.getString("status"));
				job.setInterviewDate(rs.getDate("interview_date"));
				job.setNotes(rs.getString("notes"));

				list.add(job);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public String deleteApplication(int appId, int userId) {

	    String status = "fail";

	    try {

	        DBconnection dbcon = new DBconnection();
	        con = dbcon.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	                "DELETE FROM applications WHERE app_id=? AND user_id=?");

	        ps.setInt(1, appId);
	        ps.setInt(2, userId);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            status = "success";
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}

	@Override
	public JobApplication getApplicationById(int appId, int userId) {

	    JobApplication job = null;

	    try {

	        DBconnection dbcon = new DBconnection();
	        con = dbcon.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "SELECT * FROM applications WHERE app_id=? AND user_id=?");

	        ps.setInt(1, appId);
	        ps.setInt(2, userId);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()){

	            job = new JobApplication();

	            job.setAppId(rs.getInt("app_id"));
	            job.setUserId(rs.getInt("user_id"));
	            job.setCompanyName(rs.getString("company_name"));
	            job.setJobRole(rs.getString("job_role"));
	            job.setAppliedDate(rs.getDate("applied_date"));
	            job.setStatus(rs.getString("status"));
	            job.setInterviewDate(rs.getDate("interview_date"));
	            job.setNotes(rs.getString("notes"));

	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return job;
	}

	@Override
	public String updateApplication(JobApplication job) {

	    String status = "fail";

	    try {

	        DBconnection dbcon = new DBconnection();
	        con = dbcon.getConnection();

	        PreparedStatement ps = con.prepareStatement(

	        "UPDATE applications SET company_name=?, job_role=?, applied_date=?, status=?, interview_date=?, notes=? WHERE app_id=? AND user_id=?"

	        );

	        ps.setString(1, job.getCompanyName());
	        ps.setString(2, job.getJobRole());
	        ps.setDate(3, job.getAppliedDate());
	        ps.setString(4, job.getStatus());
	        ps.setDate(5, job.getInterviewDate());
	        ps.setString(6, job.getNotes());
	        ps.setInt(7, job.getAppId());
	        ps.setInt(8, job.getUserId());

	        int rows = ps.executeUpdate();

	        if(rows>0){
	            status="success";
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
}
