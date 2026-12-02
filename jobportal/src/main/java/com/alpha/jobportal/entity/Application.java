package com.alpha.jobportal.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Application {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private int id;
@ManyToOne
private Candidate candidate;
private String status;
@ManyToOne
private Job job;
private String applicationDate;
public Application( Candidate candidate, String status, Job job, String applicationDate) {
	super();
	
	this.candidate = candidate;
	this.status = status;
	this.job = job;
	this.applicationDate = applicationDate;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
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
public Job getJob() {
	return job;
}
public void setJob(Job job) {
	this.job = job;
}
public String getApplicationDate() {
	return applicationDate;
}
public void setApplicationDate(String applicationDate) {
	this.applicationDate = applicationDate;
}
public Application() {
	super();
}

}
