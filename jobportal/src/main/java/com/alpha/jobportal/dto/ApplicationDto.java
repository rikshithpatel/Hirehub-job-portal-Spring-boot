package com.alpha.jobportal.dto;

import org.springframework.format.annotation.DateTimeFormat;

import com.alpha.jobportal.entity.Candidate;
import com.alpha.jobportal.entity.Company;
import jakarta.validation.constraints.Min;

public class ApplicationDto {
	private Candidate candidate;
	private String status;
	private String role;
	private String jobDescription;
	@Min(value=1,message="position should not be zero")
	private int noOfPosition;
	@Min(value=1,message="Salary should not be zero")
	private double salary;
	private String lastDate;
	private String qualification;
	private Company company;
	
	private String Applicationdate;
	public ApplicationDto(Candidate candidate, String status, String role, String jobDescription, int noOfPosition,
			double salary, String lastDate, String qualification, Company company,String Applicationdate) {
		super();
		this.candidate = candidate;
		this.status = status;
		this.role = role;
		this.jobDescription = jobDescription;
		this.noOfPosition = noOfPosition;
		this.salary = salary;
		this.lastDate = lastDate;
		this.qualification = qualification;
		this.company = company;
		this.Applicationdate=Applicationdate;
	}
	public ApplicationDto() {
		super();
	}
	public Candidate getCandidate() {
		return candidate;
	}
	public void setCandidate(Candidate candidate) {
		this.candidate = candidate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getJobDescription() {
		return jobDescription;
	}
	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}
	public int getNoOfPosition() {
		return noOfPosition;
	}
	public void setNoOfPosition(int noOfPosition) {
		this.noOfPosition = noOfPosition;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getLastDate() {
		return lastDate;
	}
	public void setLastDate(String lastDate) {
		this.lastDate = lastDate;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	public String getApplicationdate() {
		return Applicationdate;
	}
	public void setApplicationdate(String applicationdate) {
		Applicationdate = applicationdate;
	}
	
}
