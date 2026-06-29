package com.vikram.model;

import java.sql.Date;

public class JobApplication {

    private int appId;
    private int userId;
    private String companyName;
    private String jobRole;
    private Date appliedDate;
    private String status;
    private Date interviewDate;
    private String notes;

    public JobApplication() {

    }

    public JobApplication(int appId, int userId, String companyName,
                          String jobRole, Date appliedDate,
                          String status, Date interviewDate,
                          String notes) {

        this.appId = appId;
        this.userId = userId;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.appliedDate = appliedDate;
        this.status = status;
        this.interviewDate = interviewDate;
        this.notes = notes;
    }

    public int getAppId() {
        return appId;
    }

    public void setAppId(int appId) {
        this.appId = appId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public Date getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(Date appliedDate) {
        this.appliedDate = appliedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(Date interviewDate) {
        this.interviewDate = interviewDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "JobApplication [appId=" + appId +
                ", userId=" + userId +
                ", companyName=" + companyName +
                ", jobRole=" + jobRole +
                ", appliedDate=" + appliedDate +
                ", status=" + status +
                ", interviewDate=" + interviewDate +
                ", notes=" + notes + "]";
    }
}