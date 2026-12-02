package com.alpha.jobportal.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Experience {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private int noOfYears;
	private  String role;
	private String companyName;
	private String startDate;
	private String endDate;
	private boolean currentlyWorking;
	private String description;
	@OneToMany
	private List<Skill> listSkill;
	public Experience(int noOfYears, String role, String companyName, String startDate, String endDate,
			boolean currentlyWorking, String description, List<Skill> listSkill) {
		super();
		
		this.noOfYears = noOfYears;
		this.role = role;
		this.companyName = companyName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.currentlyWorking = currentlyWorking;
		this.description = description;
		this.listSkill = listSkill;
	}
	public Experience() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getNoOfYears() {
		return noOfYears;
	}
	public void setNoOfYears(int noOfYears) {
		this.noOfYears = noOfYears;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public boolean getCurrentlyWorking() {
		return currentlyWorking;
	}
	public void setCurrentlyWorking(boolean currentlyWorking) {
		this.currentlyWorking = currentlyWorking;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public List<Skill> getLisstSkill() {
		return listSkill;
	}
	public void setLisstSkill(List<Skill> lisstSkill) {
		this.listSkill = lisstSkill;
	}
	
  
}
