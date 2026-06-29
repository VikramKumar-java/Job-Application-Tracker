package com.vikram.DAO;

import com.vikram.model.JobApplication;
import com.vikram.model.User;

public interface UserDAOInterface {
	public String getUserData(User u);
	public String getlogin(User u);
	public String jobApplication(JobApplication job);
}
