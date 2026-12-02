package com.alpha.jobportal.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Skill {
@Id
@GeneratedValue(strategy =GenerationType.AUTO)
private int id;
private String skill;
public Skill() {
	super();
}
public Skill(String skill) {
	super();
	
	this.skill = skill;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getSkill() {
	return skill;
}
public void setSkill(String skill) {
	this.skill = skill;
}
}
