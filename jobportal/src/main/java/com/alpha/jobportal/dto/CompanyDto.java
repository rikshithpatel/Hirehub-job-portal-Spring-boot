package com.alpha.jobportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public class CompanyDto {
	private String name;
	@Email
	private String mail;
	@Pattern(regexp = "^\\d{10}$")  
	private long phone;
	private String address;
	private String companyType;
	private int noOfEmployee;
	public CompanyDto(String name, String mail, long phone, String address, String companyType, int noOfEmployee) {
		super();
		this.name = name;
		this.mail = mail;
		this.phone = phone;
		this.address = address;
		this.companyType = companyType;
		this.noOfEmployee = noOfEmployee;
	}
	public CompanyDto() {
		super();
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
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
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
	
}
