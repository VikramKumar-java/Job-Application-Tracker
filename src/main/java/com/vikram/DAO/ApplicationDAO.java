package com.vikram.DAO;

import java.util.List;

import com.vikram.model.JobApplication;

public interface ApplicationDAO {
	public String getApplication(JobApplication job);

	public List<JobApplication> getAllApplications(int userId);

	public String deleteApplication(int appId, int userId);

	public JobApplication getApplicationById(int appId, int userId);

	public String updateApplication(JobApplication job);

}
