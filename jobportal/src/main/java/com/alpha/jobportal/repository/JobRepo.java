package com.alpha.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.jobportal.entity.Job;
@Repository
public interface JobRepo extends JpaRepository<Job, Integer>{

	List<Job> findByRoleContainingIgnoreCase(String skey);

	List<Job> findByRequiredSkillsSkillContainingIgnoreCase(String skill);

	
	

	

}
