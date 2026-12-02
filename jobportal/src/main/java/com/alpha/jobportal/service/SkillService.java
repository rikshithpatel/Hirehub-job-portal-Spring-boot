package com.alpha.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alpha.jobportal.repository.CandidateRepo;
import com.alpha.jobportal.repository.SkillRepo;

@Service
public class SkillService {
	@Autowired
	private SkillRepo skillRepo;
	@Autowired
	private CandidateRepo candidateRepo;
	
	

}
