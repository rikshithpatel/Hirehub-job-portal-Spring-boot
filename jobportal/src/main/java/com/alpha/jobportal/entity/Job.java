package com.alpha.jobportal.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String role;
	private String jobDescription;
	private int noOfPosition;
	private double salary;
	private int bond;
	private int reqexperience;
	private String postedDate;
	private String lastDate;
	private String qualification;
	private String status;
	@OneToMany
	private List<Skill> requiredSkills;
	@ManyToOne
	private Company company;
	@OneToMany
	private List<Application> listAppli;
	public Job( String role, List<Skill> requiredSkills, String jobDescription, int noOfPosition, double salary,
			int bond, Company company, List<Application> listAppli, int reqexperience, String postedDate, String lastDate,
			String qualification,String status) {
		super();
		this.role = role;
		this.requiredSkills = requiredSkills;
		this.jobDescription = jobDescription;
		this.noOfPosition = noOfPosition;
		this.salary = salary;
		this.bond = bond;
		this.company = company;
		this.listAppli = listAppli;
		this.reqexperience = reqexperience;
		this.postedDate = postedDate;
		this.lastDate = lastDate;
		this.qualification = qualification;
		this.status=status;
	}
	public Job() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public List<Skill>  getRequiredSkills() {
		return requiredSkills;
	}
	public void setRequiredSkills(List<Skill>  requiredSkills) {
		this.requiredSkills = requiredSkills;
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
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	public List<Application> getListAppli() {
		return listAppli;
	}
	public void setListAppli(List<Application> listAppli) {
		this.listAppli = listAppli;
	}
	public int getExperience() {
		return reqexperience;
	}
	public void setExperience(int experience) {
		this.reqexperience = experience;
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
	public int getReqexperience() {
		return reqexperience;
	}
	public void setReqexperience(int reqexperience) {
		this.reqexperience = reqexperience;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
	
}
