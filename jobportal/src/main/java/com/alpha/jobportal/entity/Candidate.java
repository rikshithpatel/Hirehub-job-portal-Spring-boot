package com.alpha.jobportal.entity;


import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Candidate {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;

	private int age;
	private String mail;
	private String gender;
	private long phone;
	@OneToMany(fetch = FetchType.EAGER)
	private List<Education> listEdu;
	@OneToMany(fetch = FetchType.EAGER)
	private List<Experience> listexp;
	@OneToMany(fetch = FetchType.EAGER)
	private List<Skill> listSkill;
	@OneToMany(fetch = FetchType.EAGER)
	private List<Application> listapp;
	public Candidate( String name, int age,String mail, String gender, long phone, List<Education> listEdu,
			List<Experience> listexp, List<Skill> listSkill, List<Application> listapp) {
		super();
		
		this.name = name;
		this.age = age;
		this.mail=mail;
		this.gender = gender;
		this.phone = phone;
		
		this.listEdu = listEdu;
		this.listexp = listexp;
		this.listSkill = listSkill;
		this.listapp = listapp;
	}
	public Candidate() {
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
	public List<Education> getListEdu() {
		return listEdu;
	}
	public void setListEdu(List<Education> listEdu) {
		this.listEdu = listEdu;
	}
	public List<Experience> getListexp() {
		return listexp;
	}
	public void setListexp(List<Experience> listexp) {
		this.listexp = listexp;
	}
	public List<Skill> getListSkill() {
		return listSkill;
	}
	public void setListSkill(List<Skill> listSkill) {
		this.listSkill = listSkill;
	}
	public List<Application> getListapp() {
		return listapp;
	}
	public void setListapp(List<Application> listapp) {
		this.listapp = listapp;
	}
 
}
