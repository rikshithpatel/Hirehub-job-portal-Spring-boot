package com.alpha.jobportal.service;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


import com.alpha.jobportal.dto.ApplicationDto;
import com.alpha.jobportal.dto.CandidateDto;
import com.alpha.jobportal.dto.ResponseStructure;
import com.alpha.jobportal.dto.Searchjobdto;
import com.alpha.jobportal.dto.UpdateSkillDto;
import com.alpha.jobportal.entity.Application;
import com.alpha.jobportal.entity.Candidate;
import com.alpha.jobportal.entity.Job;
import com.alpha.jobportal.entity.Skill;
import com.alpha.jobportal.exception.ApplicationNotFoundException;
import com.alpha.jobportal.exception.CandidateNotFoundException;
import com.alpha.jobportal.exception.JobNotFoundException;
import com.alpha.jobportal.exception.SkillNotFoundException;
import com.alpha.jobportal.repository.AppicationRepo;
import com.alpha.jobportal.repository.CandidateRepo;
import com.alpha.jobportal.repository.JobRepo;
import com.alpha.jobportal.repository.SkillRepo;

import jakarta.transaction.Transactional;

@Service
public class CandidateService {
	@Autowired
	private CandidateRepo candidateRepo;
	@Autowired
	private JobRepo jobRepo;
	@Autowired
	private AppicationRepo applicationRepo;
	@Autowired
	private SkillRepo skillRepo;
	
	public void registerCadidate(CandidateDto candidateDto) {
		Candidate candidate=new Candidate();
		candidate.setName(candidateDto.getName());
		candidate.setAge(candidateDto.getAge());
		candidate.setGender(candidateDto.getGender());
		candidate.setMail(candidateDto.getMail());
		candidate.setPhone(candidateDto.getPhone());
		candidateRepo.save(candidate);
		
	}

	public void deleteCandidate(int Id) {
		Candidate candidate=candidateRepo.findById(Id).orElseThrow(()->new CandidateNotFoundException());
		candidateRepo.delete(candidate);
	}
	
	public Candidate candidatefindById(int id) {
		 Candidate candidate=candidateRepo.findById(id).orElseThrow(()->new CandidateNotFoundException());
		 return candidate;
	}

	public ResponseStructure<List<Searchjobdto>> skillSearchbyskey(String skey) {
			List<Job> byRole=jobRepo.findByRoleContainingIgnoreCase(skey);
			List<Job> bySkill=jobRepo.findByRequiredSkillsSkillContainingIgnoreCase(skey);
			
			Set<Job> resultjob=new LinkedHashSet<Job>();
			resultjob.addAll(byRole);
			resultjob.addAll(bySkill);
			
			if(resultjob.isEmpty()) {
				throw new RuntimeException("No job Found");
			}
			List<Searchjobdto> searchdto=new ArrayList<Searchjobdto>();
			
			for (Job job:resultjob) {
				
				Searchjobdto dto=new Searchjobdto();
				dto.setCompany(job.getCompany());
				dto.setJobDescription(job.getJobDescription());
				dto.setNoOfPosition(job.getNoOfPosition());
				dto.setQualification(job.getQualification());
				dto.setReqexperience(job.getReqexperience());
				dto.setRole(job.getRole());
				dto.setSalary(job.getSalary());
				dto.setBond(job.getBond());
				dto.setPostedDate(job.getPostedDate());
				dto.setLastDate(job.getLastDate());
				searchdto.add(dto);
			}
			
			ResponseStructure<List<Searchjobdto>> rs=new ResponseStructure<List<Searchjobdto>>();
			rs.setStatuscode(HttpStatus.FOUND.value());
			rs.setMessage("Job are found with "+skey);
			rs.setData(searchdto);
			return rs;
	}

	public ResponseStructure<ApplicationDto> applyCandidateJob(int candidateid, int jobid) {

	    // Find candidate
	    Candidate candidate = candidateRepo.findById(candidateid).orElseThrow(() -> new CandidateNotFoundException());

	    // Find job
	    Job job = jobRepo.findById(jobid).orElseThrow(() -> new JobNotFoundException());

	    // Check whether candidate already applied
	    if (applicationRepo.existsByCandidateIdAndJobId(candidateid, jobid)) {
	        throw new RuntimeException("Candidate already applied for this job");
	    }

	    // Get today's date
	    LocalDate today = LocalDate.now();
	    DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");
	    String todayDate = today.format(formatter);
	    // Convert job last date into LocalDate
	    LocalDate lastDate =LocalDate.parse(job.getLastDate(), formatter);
	    // Check job status
	    if (!job.getStatus().equalsIgnoreCase("active")) {
	        throw new RuntimeException("Job is inactive");
	    }
	    // Check application last date
	    if (lastDate.isBefore(today)) {
	        throw new RuntimeException("Application last date has expired");
	    }

	    // Create Application entity
	    Application application =new Application(candidate, "Applied", job, todayDate);

	    // Save application
	    Application savedApplication =applicationRepo.save(application);

	    // Create DTO
	    ApplicationDto applicationDto = new ApplicationDto();

	    applicationDto.setCandidate(savedApplication.getCandidate());
	    applicationDto.setStatus(savedApplication.getStatus());
	    applicationDto.setRole(savedApplication.getJob().getRole());
	    applicationDto.setJobDescription(savedApplication.getJob().getJobDescription());
	    applicationDto.setNoOfPosition(savedApplication.getJob().getNoOfPosition());
	    applicationDto.setSalary(savedApplication.getJob().getSalary());
	    applicationDto.setLastDate(savedApplication.getJob().getLastDate());
	    applicationDto.setQualification(savedApplication.getJob().getQualification());
	    applicationDto.setCompany(savedApplication.getJob().getCompany());
	    applicationDto.setApplicationdate(savedApplication.getApplicationDate());
	    
	    List<Application> candidateApplication =candidate.getListapp();
	    candidateApplication.add(savedApplication);
	    candidate.setListapp(candidateApplication);
	    candidateRepo.save(candidate);

	    // Response
	    ResponseStructure<ApplicationDto> response =new ResponseStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("Applied Successfully");
	    response.setData(applicationDto);
	    return response;
	}
	
	
	@Transactional
	public ResponseStructure<ApplicationDto> candidateApplicationCheckStatus(int candidateid, int applicationid) {

	    Candidate candidate = candidateRepo.findById(candidateid).orElseThrow(() -> new CandidateNotFoundException());
	    Application application = applicationRepo.findById(applicationid).orElseThrow(() -> new ApplicationNotFoundException());

	    if (application.getCandidate().getId() != candidate.getId()) {
	        throw new RuntimeException(
	                "Candidate does not have an application with this id.");
	    }

	    // Get Job while Hibernate session is active
	    Job job = application.getJob();

	    ApplicationDto dto = new ApplicationDto();

	    dto.setCandidate(application.getCandidate());
	    dto.setStatus(application.getStatus());

	    dto.setRole(job.getRole());
	    dto.setJobDescription(job.getJobDescription());
	    dto.setNoOfPosition(job.getNoOfPosition());
	    dto.setSalary(job.getSalary());
	    dto.setLastDate(job.getLastDate());
	    dto.setQualification(job.getQualification());
	    dto.setCompany(job.getCompany());

	    dto.setApplicationdate(application.getApplicationDate());

	    ResponseStructure<ApplicationDto> rs =new ResponseStructure<>();

	    rs.setStatuscode(HttpStatus.OK.value());
	    rs.setMessage("Application status fetched successfully");
	    rs.setData(dto);

	    return rs;
	}

	public ResponseStructure<ApplicationDto> candiApplicationWithdraw(int candidateid, int applicationid) {
		Candidate candidate=candidateRepo.findById(candidateid).orElseThrow(()->new CandidateNotFoundException());
		Application application=applicationRepo.findById(applicationid).orElseThrow(()->new ApplicationNotFoundException());
		
		if(application.getCandidate().getId()!=candidate.getId()) {
			throw new RuntimeException("Candidate doesnot having this Application");
		}
		if(application.getStatus().equalsIgnoreCase("withdraw")) {
			throw new RuntimeException("Application is already withdraw");
		}
		
		 // Change status
	    application.setStatus("withdraw");
	    
		 Application savedApplication = applicationRepo.save(application);
		 Job job = savedApplication.getJob();

		    // Create DTO
		    ApplicationDto dto = new ApplicationDto();

		    dto.setCandidate(savedApplication.getCandidate());
		    dto.setStatus(savedApplication.getStatus());

		    dto.setRole(job.getRole());
		    dto.setJobDescription(job.getJobDescription());
		    dto.setNoOfPosition(job.getNoOfPosition());
		    dto.setSalary(job.getSalary());
		    dto.setLastDate(job.getLastDate());
		    dto.setQualification(job.getQualification());
		    dto.setCompany(job.getCompany());

		    dto.setApplicationdate(savedApplication.getApplicationDate());

		    // Response
		    ResponseStructure<ApplicationDto> rs =new ResponseStructure<>();

		    rs.setStatuscode(HttpStatus.OK.value());
		    rs.setMessage("Application withdrawn successfully");
		    rs.setData(dto);

		    return rs;
		}

	public ResponseStructure<List<Application>> candidateApplicationList(int candidateid) {
		Candidate candidate=candidateRepo.findById(candidateid).orElseThrow(()->new CandidateNotFoundException());
		List<Application> application=candidate.getListapp();
		
		ResponseStructure<List<Application>> rs=new ResponseStructure<List<Application>>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("These are the application of the candidate");
		rs.setData(application);
		return rs;
	}

	public ResponseStructure<Candidate> updateCandidateDetails(int candidateid, CandidateDto candidate) {
		Candidate existing= candidateRepo.findById(candidateid).orElseThrow(()->new CandidateNotFoundException());
		existing.setName(candidate.getName());
		existing.setPhone(candidate.getPhone());
		existing.setMail(candidate.getMail());
		existing.setGender(candidate.getGender());
		existing.setAge(candidate.getAge());
		candidateRepo.save(existing);
		ResponseStructure<Candidate> rs=new ResponseStructure<Candidate>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Candidate details are updated");
		rs.setData(existing);
		return rs;
	}
	@Transactional
	public ResponseStructure<Candidate> updateCandidateSkills(int candidateid, UpdateSkillDto skill) {
		Candidate candidate=candidateRepo.findById(candidateid).orElseThrow(()->new CandidateNotFoundException());
		List<Skill> existingSkill=candidate.getListSkill();
		
		if(existingSkill==null) {
			existingSkill=new ArrayList<Skill>();
			candidate.setListSkill(existingSkill);
		}
		
		if(skill.getRemoveSkills()!=null) {
			for (String s1:skill.getRemoveSkills()) {
				existingSkill.removeIf(s->s.getSkill().equalsIgnoreCase(s1));
			}
		}
		if(skill.getAddSkills()!=null) {
			for(String s1:skill.getAddSkills()) {
				boolean alreadyExisted=existingSkill.stream().anyMatch(s->s.getSkill().equalsIgnoreCase(s1));
				if(!alreadyExisted) {
					Skill newSkill = skillRepo.save(new Skill(s1)); 
					existingSkill.add(newSkill);
				}
			}
		}
		Candidate updatedCandidate = candidateRepo.save(candidate);
		ResponseStructure<Candidate> response = new ResponseStructure<>(); 
		response.setStatuscode(HttpStatus.OK.value());
		response.setMessage("Candidate skills updated successfully");
		response.setData(updatedCandidate); 
		return response;
	}

	public void deleteSkillByCandidateid(int candidateid, int skillid) {
		Candidate candidate=candidateRepo.findById(candidateid).orElseThrow(()->new CandidateNotFoundException());
		Skill skill=skillRepo.findById(skillid).orElseThrow(()->new SkillNotFoundException());
		if(candidate.getListSkill().contains(skill)) {
			candidate.getListSkill().remove(skill);
			candidateRepo.save(candidate);
			skillRepo.delete(skill);
			
		}
		else {
			throw new RuntimeException("Skill doesnot belongs to this Candidate");
		}
	}

	public ResponseStructure<List<Skill>> candidateGetSkills(int candidateid) {
		Candidate candidate=candidateRepo.findById(candidateid).orElseThrow(()->new CandidateNotFoundException());
		List<Skill> listSkill=candidate.getListSkill();
				
		ResponseStructure<List<Skill>> rs=new ResponseStructure<List<Skill>>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Candidate having these skills");
		rs.setData(listSkill);
		return rs;
	}

	public ResponseStructure<List<Application>> getApplicationsHistory(int candidateid) {
		Candidate candidate=candidateRepo.findById(candidateid).orElseThrow(()->new CandidateNotFoundException());
		List<Application> applicationHistory=candidate.getListapp();
		ResponseStructure<List<Application>> rs=new ResponseStructure<List<Application>>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Candidate Apllication History");
		rs.setData(applicationHistory);
		return rs;
	}
	
	
	
	
	}

