package com.alpha.jobportal.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Company {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private String mail;
	private long phone;
	private String Address;
	private String companyType;
	private int noOfEmployee;
	@OneToMany(mappedBy="company",fetch = FetchType.EAGER)
	private List<Job> listJob;
	public Company(String name, String mail, long phone, String address, String companyType, int noOfEmployee,
			List<Job> listJob) {
		super();
		this.name = name;
		this.mail = mail;
		this.phone = phone;
		Address = address;
		this.companyType = companyType;
		this.noOfEmployee = noOfEmployee;
		this.listJob = listJob;
	}
	public Company() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public String getCompanyType() {
		return companyType;
	}
	public void setCompanyType(String companyType) {
		this.companyType = companyType;
	}
	public int getNoOfEmployee() {
		return noOfEmployee;
	}
	public void setNoOfEmployee(int noOfEmployee) {
		this.noOfEmployee = noOfEmployee;
	}
	public List<Job> getListJob() {
		return listJob;
	}
	public void setListJob(List<Job> listJob) {
		this.listJob = listJob;
	}
	

}
