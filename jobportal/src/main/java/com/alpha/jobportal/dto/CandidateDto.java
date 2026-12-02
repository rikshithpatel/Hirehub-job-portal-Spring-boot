package com.alpha.jobportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

public class CandidateDto {
	private String name;
	@Min(value = 1,message = "Age Should be Greater than 1")
	@Max(value = 100,message = "Age should be less than 100")
	private int age;
	@Email
	private String mail;
	private String gender;
	@Pattern(regexp = "^\\d{10}$")  
	private long phone;
	public CandidateDto(String name, int age, String mail, String gender, long phone) {
		super();
		this.name = name;
		
		
		this.age = age;
		this.mail = mail;
		this.gender = gender;
		this.phone = phone;
	}
	public CandidateDto() {
		super();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	
}
