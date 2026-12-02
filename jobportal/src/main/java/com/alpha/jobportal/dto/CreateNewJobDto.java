package com.alpha.jobportal.dto;

import java.util.List;

import com.alpha.jobportal.entity.Skill;

import jakarta.validation.constraints.Min;

public class CreateNewJobDto {
	private String role;
	private String jobDescription;
	@Min(value=1,message="position should not be zero")
	private int noOfPosition;
	@Min(value=1,message="salary should not be zero")
	private double salary;
	private int bond;
	private int reqexperience;
	private String postedDate;
	private String lastDate;
	private String qualification;
	private List<Skill> requiredSkills;
	public CreateNewJobDto(String role, String jobDescription, int noOfPosition, double salary, int bond, int reqexperience,
			String postedDate, String lastDate, String qualification, List<Skill> requiredSkills) {
		super();
		this.role = role;
		this.jobDescription = jobDescription;
		this.noOfPosition = noOfPosition;
		this.salary = salary;
		this.bond = bond;
		this.reqexperience = reqexperience;
		this.postedDate = postedDate;
		this.lastDate = lastDate;
		this.qualification = qualification;
		this.requiredSkills = requiredSkills;
	}
	public CreateNewJobDto() {
		super();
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
	public int getBond() {
		return bond;
	}
	public void setBond(int bond) {
		this.bond = bond;
	}
	public int getReqexperience() {
		return reqexperience;
	}
	public void setReqexperience(int reqexperience) {
		this.reqexperience = reqexperience;
	}
	public String getPostedDate() {
		return postedDate;
	}
	public void setPostedDate(String postedDate) {
		this.postedDate = postedDate;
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
	public List<Skill> getRequiredSkills() {
		return requiredSkills;
	}
	public void setRequiredSkills(List<Skill> requiredSkills) {
		this.requiredSkills = requiredSkills;
	}
	
	
	
	
}
